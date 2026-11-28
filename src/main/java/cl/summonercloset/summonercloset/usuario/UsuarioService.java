package cl.summonercloset.summonercloset.usuario;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final RolUsuarioRepository rolRepository;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repository, RolUsuarioRepository rolRepository, PasswordEncoder encoder) {
        this.repository = repository;
        this.rolRepository = rolRepository;
        this.encoder = encoder;
    }

    public Usuario registrar(Usuario datos) {
        validarClave(datos.getClave());
        String correo = datos.getCorreo().trim().toLowerCase();
        if (repository.existsByCorreoIgnoreCase(correo)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "correo ya esta registrado");
        }
        datos.setId(null);
        datos.setCorreo(correo);
        datos.setClave(encoder.encode(datos.getClave()));
        datos.setRol(buscarRol("cliente"));
        return repository.save(datos);
    }

    public Usuario iniciarSesion(LoginRequest datos) {
        if (datos.correo() == null || datos.clave() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "correo y contraseña son obligatorios");
        }
        Usuario usuario = repository.findByCorreoIgnoreCase(datos.correo().trim())
                .filter(u -> encoder.matches(datos.clave(), u.getClave()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "correo o contraseña incorrectos"));
        if (Boolean.TRUE.equals(datos.comoAdmin()) && !usuario.getRol().getId().equals("admin")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "esta cuenta no es de administrador");
        }
        return usuario;
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Usuario buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario " + id + " no existe"));
    }

    public Usuario actualizar(Long id, Usuario datos) {
        Usuario usuario = buscar(id);
        String correo = datos.getCorreo().trim().toLowerCase();
        repository.findByCorreoIgnoreCase(correo)
                .filter(otro -> !otro.getId().equals(id))
                .ifPresent(otro -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "correo ya esta registrado");
                });
        usuario.setNombre(datos.getNombre());
        usuario.setCorreo(correo);
        if (datos.getRol() != null && datos.getRol().getId() != null) {
            usuario.setRol(buscarRol(datos.getRol().getId()));
        }
        if (datos.getClave() != null && !datos.getClave().isBlank()) {
            validarClave(datos.getClave());
            usuario.setClave(encoder.encode(datos.getClave()));
        }
        return repository.save(usuario);
    }

    public void eliminar(Long id) {
        repository.delete(buscar(id));
    }

    private RolUsuario buscarRol(String id) {
        return rolRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "El rol " + id + " no existe"));
    }

    private void validarClave(String clave) {
        if (clave == null || clave.length() < 6 || clave.length() > 20) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña debe tener entre 6 y 20 caracteres");
        }
    }
}