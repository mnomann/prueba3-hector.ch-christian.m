package cl.ufro.isoft.rickmorty.client;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import cl.ufro.isoft.rickmorty.model.Personaje;
import cl.ufro.isoft.rickmorty.model.Ubicacion;

/**
 * Cliente HTTP de la Rick and Morty API, compartido por todos los desafíos.
 * <p>
 * La API limita la cantidad de peticiones, así que cada respuesta se guarda en memoria y no se vuelve a pedir.
 * Para traer varios personajes se usa una sola petición: /api/character/1,2,3.
 * <p>
 * Para otras consultas se puede usar {@link #get(String, Class)}, que también pasa por la caché.
 */
@Component
public class RickAndMortyClient {

	private static final String URL_API = "https://rickandmortyapi.com/api";

	private final RestClient restClient = RestClient.create(URL_API);
	private final Map<String, Object> cache = new ConcurrentHashMap<>();

	/** Personajes con los IDs indicados, en una sola petición. */
	public List<Personaje> personajes(Collection<Integer> ids) {
		if (ids.isEmpty()) {
			return List.of();
		}
		if (ids.size() == 1) {
			// Con un solo ID la API responde un objeto y no un arreglo
			return List.of(get("/character/" + ids.iterator().next(), Personaje.class));
		}
		String lista = ids.stream().map(String::valueOf).collect(Collectors.joining(","));
		return List.of(get("/character/" + lista, Personaje[].class));
	}

	/** Ubicación con el ID indicado, o vacío si la API responde 404. */
	public Optional<Ubicacion> ubicacion(int id) {
		try {
			return Optional.ofNullable(get("/location/" + id, Ubicacion.class));
		}
		catch (HttpClientErrorException.NotFound e) {
			return Optional.empty();
		}
	}

	/** GET a la API con caché: la clave es la ruta, por ejemplo "/character/1,2". */
	public <T> T get(String ruta, Class<T> tipo) {
		Object guardado = cache.get(ruta);
		if (guardado != null) {
			return tipo.cast(guardado);
		}
		T respuesta = restClient.get().uri(ruta).retrieve().body(tipo);
		if (respuesta != null) {
			cache.put(ruta, respuesta);
		}
		return respuesta;
	}

}
