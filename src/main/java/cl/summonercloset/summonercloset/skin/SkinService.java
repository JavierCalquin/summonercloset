package cl.summonercloset.summonercloset.skin;

import cl.summonercloset.summonercloset.campeon.CampeonService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class SkinService {

    private final SkinRepository repository;
    private final CampeonService campeonService;

    public SkinService(SkinRepository repository, CampeonService campeonService) {
        this.repository = repository;
        this.campeonService = campeonService;
    }

    public List<Skin> listar(String campeonId) {
        campeonService.buscar(campeonId); // 404 si el campeón no existe
        return repository.findByCampeonIdOrderById(campeonId);
    }

    public Skin buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Skin " + id + " no existe"));
    }

    public Skin crear(String campeonId, Skin datos) {
        datos.setId(null);
        datos.setCampeon(campeonService.buscar(campeonId));
        return repository.save(datos);
    }

    public Skin actualizar(Long id, Skin datos) {
        Skin skin = buscar(id);
        skin.setName(datos.getName());
        skin.setImage(datos.getImage());
        return repository.save(skin);
    }

    public void eliminar(Long id) {
        repository.delete(buscar(id));
    }
}