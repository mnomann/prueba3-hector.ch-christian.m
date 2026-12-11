package cl.ufro.isoft.rickmorty.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import cl.ufro.isoft.rickmorty.dto.EpisodeDto;
import cl.ufro.isoft.rickmorty.service.EpisodeService;

// Desafío 4
@RestController
public class EpisodeController {

    private final EpisodeService service;

    public EpisodeController(EpisodeService service) {
        this.service = service;
    }

    @GetMapping("/episodes/season/{season}")
    public ResponseEntity<?> bySeason(@PathVariable("season") String season) {
        List<EpisodeDto> result = service.getBySeason(season);
        if (result == null) {
            return ResponseEntity.status(404).body(Map.of("error",
                    "Temporada '" + season + "' no encontrada. Temporadas válidas: 1, 2, 3, 4, 5"));
        }
        return ResponseEntity.ok(result);
    }
}
