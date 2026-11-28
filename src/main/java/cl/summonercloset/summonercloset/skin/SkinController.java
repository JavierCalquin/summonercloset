package cl.summonercloset.summonercloset.skin;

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
public class SkinController {

    private final SkinService service;

    public SkinController(SkinService service) {
        this.service = service;
    }

    @GetMapping("/api/campeones/{campeonId}/skins")
    public List<Skin> listar(@PathVariable String campeonId) {
        return service.listar(campeonId);
    }

    @GetMapping("/api/skins/{id}")
    public Skin obtener(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping("/api/campeones/{campeonId}/skins")
    public ResponseEntity<Skin> crear(@PathVariable String campeonId, @Valid @RequestBody Skin skin) {
        Skin guardada = service.crear(campeonId, skin);
        return ResponseEntity.created(URI.create("/api/skins/" + guardada.getId())).body(guardada);
    }

    @PutMapping("/api/skins/{id}")
    public Skin actualizar(@PathVariable Long id, @Valid @RequestBody Skin datos) {
        return service.actualizar(id, datos);
    }

    @DeleteMapping("/api/skins/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}