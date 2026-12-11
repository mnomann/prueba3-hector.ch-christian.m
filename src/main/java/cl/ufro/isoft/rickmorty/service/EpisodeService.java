package cl.ufro.isoft.rickmorty.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.ufro.isoft.rickmorty.client.RickMortyClient;
import cl.ufro.isoft.rickmorty.dto.EpisodeDto;
import cl.ufro.isoft.rickmorty.model.EpisodePage;

// Desafío 4
@Service
public class EpisodeService {

    private final RickMortyClient api;

    public EpisodeService(RickMortyClient api) {
        this.api = api;
    }

    // Devuelve null si la temporada no es 1 a 5
    public List<EpisodeDto> getBySeason(String season) {
        if (!season.matches("[1-5]")) {
            return null;
        }
        // Filtro por código: S01 trae S01E01..S01E11 (cabe en 1 página)
        EpisodePage page = api.get("/episode/?episode={code}", EpisodePage.class, "S0" + season);
        return page.results().stream()
                .map(e -> new EpisodeDto(e.episode(), e.name(), e.air_date(), e.characters().size()))
                .toList();
    }
}
