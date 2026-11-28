package cl.summonercloset.summonercloset.chroma;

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
public class ChromaController {

    private final ChromaService service;

    public ChromaController(ChromaService service) {
        this.service = service;
    }

    @GetMapping("/api/skins/{skinId}/chromas")
    public List<Chroma> listar(@PathVariable Long skinId) {
        return service.listar(skinId);
    }

    @GetMapping("/api/chromas/{id}")
    public Chroma obtener(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping("/api/skins/{skinId}/chromas")
    public ResponseEntity<Chroma> crear(@PathVariable Long skinId, @Valid @RequestBody Chroma chroma) {
        Chroma guardado = service.crear(skinId, chroma);
        return ResponseEntity.created(URI.create("/api/chromas/" + guardado.getId())).body(guardado);
    }

    @PutMapping("/api/chromas/{id}")
    public Chroma actualizar(@PathVariable Long id, @Valid @RequestBody Chroma datos) {
        return service.actualizar(id, datos);
    }

    @DeleteMapping("/api/chromas/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}