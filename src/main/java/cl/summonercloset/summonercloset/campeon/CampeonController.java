package cl.summonercloset.summonercloset.campeon;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/campeones")
public class CampeonController {

    private final CampeonService service;

    public CampeonController(CampeonService service) {
        this.service = service;
    }

    @GetMapping
    public List<Campeon> listar(@RequestParam(required = false) String name,
                                @RequestParam(required = false) String role) {
        return service.listar(name, role);
    }

    @GetMapping("/{id}")
    public Campeon obtener(@PathVariable String id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Campeon> crear(@Valid @RequestBody Campeon campeon) {
        Campeon guardado = service.crear(campeon);
        return ResponseEntity.created(URI.create("/api/campeones/" + guardado.getId())).body(guardado);
    }

    @PutMapping("/{id}")
    public Campeon actualizar(@PathVariable String id, @Valid @RequestBody Campeon datos) {
        return service.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}