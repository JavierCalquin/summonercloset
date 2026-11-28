package cl.summonercloset.summonercloset.favorito;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios/{usuarioId}/favoritos")
public class FavoritoController {

    private final FavoritoService service;

    public FavoritoController(FavoritoService service) {
        this.service = service;
    }

    @GetMapping
    public List<String> listar(@PathVariable Long usuarioId) {
        return service.listar(usuarioId);
    }

    @PutMapping("/{campeonId}")
    public ResponseEntity<Void> agregar(@PathVariable Long usuarioId, @PathVariable String campeonId) {
        service.agregar(usuarioId, campeonId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{campeonId}")
    public ResponseEntity<Void> quitar(@PathVariable Long usuarioId, @PathVariable String campeonId) {
        service.quitar(usuarioId, campeonId);
        return ResponseEntity.noContent().build();
    }
}