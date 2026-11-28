package cl.summonercloset.summonercloset.campeon;

import cl.summonercloset.summonercloset.posicion.Posicion;
import cl.summonercloset.summonercloset.posicion.PosicionService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class CampeonService {

    private final CampeonRepository repository;
    private final PosicionService posicionService;

    public CampeonService(CampeonRepository repository, PosicionService posicionService) {
        this.repository = repository;
        this.posicionService = posicionService;
    }

    public List<Campeon> listar(String name, String role) {
        boolean sinName = name == null || name.isBlank();
        boolean sinRole = role == null || role.isBlank() || role.equals("todos");

        if (sinName && sinRole) {
            return repository.findAll();
        }
        if (sinRole) {
            return repository.findByNameContainingIgnoreCase(name);
        }
        if (sinName) {
            return repository.findByRoleId(role);
        }
        return repository.findByNameContainingIgnoreCaseAndRoleId(name, role);
    }

    public Campeon buscar(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Campeon " + id + " no existe"));
    }

    public Campeon crear(Campeon campeon) {
        if (repository.existsById(campeon.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un campeon con id " + campeon.getId());
        }
        campeon.setRole(buscarPosicion(campeon.getRole()));
        return repository.save(campeon);
    }

    public Campeon actualizar(String id, Campeon datos) {
        Campeon campeon = buscar(id);
        campeon.setName(datos.getName());
        campeon.setRole(buscarPosicion(datos.getRole()));
        campeon.setImage(datos.getImage());
        campeon.setDescription(datos.getDescription());
        return repository.save(campeon);
    }

    public void eliminar(String id) {
        repository.delete(buscar(id));
    }

    private Posicion buscarPosicion(Posicion role) {
        if (role == null || role.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La posicion es obligatoria");
        }
        return posicionService.buscar(role.getId());
    }
}