package cl.summonercloset.summonercloset.usuario;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping("/api/usuarios")
    public ResponseEntity<Usuario> registrar(@Valid @RequestBody Usuario usuario) {
        Usuario guardado = service.registrar(usuario);
        return ResponseEntity.created(URI.create("/api/usuarios/" + guardado.getId())).body(guardado);
    }

    @PostMapping("/api/sesiones")
    public Usuario iniciarSesion(@RequestBody LoginRequest datos) {
        return service.iniciarSesion(datos);
    }

    @GetMapping("/api/usuarios")
    public List<Usuario> listar() {
        return service.listar();
    }

    @GetMapping("/api/usuarios/{id}")
    public Usuario obtener(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/api/usuarios/{id}")
    public Usuario actualizar(@PathVariable Long id, @Valid @RequestBody Usuario datos) {
        return service.actualizar(id, datos);
    }

    @DeleteMapping("/api/usuarios/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}