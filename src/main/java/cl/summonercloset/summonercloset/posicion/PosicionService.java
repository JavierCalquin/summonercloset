package cl.summonercloset.summonercloset.posicion;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class PosicionService {

    private final PosicionRepository repository;

    public PosicionService(PosicionRepository repository) {
        this.repository = repository;
    }

    public List<Posicion> listar() {
        return repository.findAll();
    }

    public Posicion buscar(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "La posicion " + id + " no existe"));
    }
}