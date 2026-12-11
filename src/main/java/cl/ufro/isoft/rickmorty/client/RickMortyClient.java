package cl.ufro.isoft.rickmorty.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class RickMortyClient {

    private final RestClient rest = RestClient.create("https://rickandmortyapi.com/api");

    // Lanza HttpClientErrorException.NotFound si la API responde 404
    public <T> T get(String uri, Class<T> type, Object... vars) {
        return rest.get().uri(uri, vars).retrieve().body(type);
    }
}
