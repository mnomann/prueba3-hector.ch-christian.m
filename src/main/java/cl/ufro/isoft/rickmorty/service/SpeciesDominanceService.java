package cl.ufro.isoft.rickmorty.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import cl.ufro.isoft.rickmorty.client.RickMortyClient;
import cl.ufro.isoft.rickmorty.dto.FrequentCharacterDto;
import cl.ufro.isoft.rickmorty.dto.SpeciesDominanceDto;
import cl.ufro.isoft.rickmorty.model.ApiCharacter;
import cl.ufro.isoft.rickmorty.model.CharacterPage;

// Desafío 2
@Service
public class SpeciesDominanceService {

    private final RickMortyClient api;

    public SpeciesDominanceService(RickMortyClient api) {
        this.api = api;
    }

    // Devuelve null si la especie no existe
    public SpeciesDominanceDto getDominance(String species) {
        List<ApiCharacter> found = new ArrayList<>();
        try {
            int page = 1;
            int pages;
            do {
                CharacterPage p = api.get("/character/?species={s}&page={p}", CharacterPage.class, species, page);
                // El filtro de la API es parcial ("Human" trae "Humanoid"): se filtra exacto
                p.results().stream().filter(c -> c.species().equalsIgnoreCase(species)).forEach(found::add);
                pages = p.info().pages();
            } while (++page <= pages);
        } catch (HttpClientErrorException.NotFound e) {
            // sin resultados
        }
        if (found.isEmpty()) {
            return null;
        }
        // Más episodios; en empate, menor ID
        ApiCharacter top = found.stream()
                .min(Comparator.comparingInt((ApiCharacter c) -> -c.episode().size())
                        .thenComparingInt(ApiCharacter::id))
                .get();
        return new SpeciesDominanceDto(found.get(0).species(), found.size(),
                new FrequentCharacterDto(top.id(), top.name(), top.episode().size()));
    }
}
