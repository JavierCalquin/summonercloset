package cl.summonercloset.summonercloset.chroma;

import cl.summonercloset.summonercloset.skin.Skin;
import cl.summonercloset.summonercloset.skin.SkinService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class ChromaService {

    private final ChromaRepository repository;
    private final SkinService skinService;

    public ChromaService(ChromaRepository repository, SkinService skinService) {
        this.repository = repository;
        this.skinService = skinService;
    }

    public List<Chroma> listar(Long skinId) {
        skinService.buscar(skinId);
        return repository.findBySkinIdOrderById(skinId);
    }

    public Chroma buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chroma " + id + " no existe"));
    }

    public Chroma crear(Long skinId, Chroma datos) {
        datos.setId(null);
        Skin skin = skinService.buscar(skinId);
        datos.setSkin(skin);
        return repository.save(datos);
    }

    public Chroma actualizar(Long id, Chroma datos) {
        Chroma chroma = buscar(id);
        chroma.setName(datos.getName());
        chroma.setImage(datos.getImage());
        return repository.save(chroma);
    }

    public void eliminar(Long id) {
        repository.delete(buscar(id));
    }
}