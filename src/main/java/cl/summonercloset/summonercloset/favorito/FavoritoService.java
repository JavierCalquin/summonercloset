package cl.summonercloset.summonercloset.favorito;

import cl.summonercloset.summonercloset.campeon.Campeon;
import cl.summonercloset.summonercloset.campeon.CampeonService;
import cl.summonercloset.summonercloset.usuario.Usuario;
import cl.summonercloset.summonercloset.usuario.UsuarioService;
import java.util.List;
import org.springframework.stereotype.Service;


@Service
public class FavoritoService {

    private final FavoritoRepository repository;
    private final UsuarioService usuarioService;
    private final CampeonService campeonService;

    public FavoritoService(FavoritoRepository repository, UsuarioService usuarioService, CampeonService campeonService) {
        this.repository = repository;
        this.usuarioService = usuarioService;
        this.campeonService = campeonService;
    }

    public List<String> listar(Long usuarioId) {
        usuarioService.buscar(usuarioId);
        return repository.findByUsuarioId(usuarioId).stream()
                .map(favorito -> favorito.getCampeon().getId())
                .toList();
    }

    public void agregar(Long usuarioId, String campeonId) {
        Usuario usuario = usuarioService.buscar(usuarioId);
        Campeon campeon = campeonService.buscar(campeonId);
        if (!repository.existsByUsuarioIdAndCampeonId(usuarioId, campeonId)) {
            repository.save(new Favorito(usuario, campeon));
        }
    }

    public void quitar(Long usuarioId, String campeonId) {
        usuarioService.buscar(usuarioId);
        campeonService.buscar(campeonId);
        repository.findByUsuarioIdAndCampeonId(usuarioId, campeonId).ifPresent(repository::delete);
    }
}