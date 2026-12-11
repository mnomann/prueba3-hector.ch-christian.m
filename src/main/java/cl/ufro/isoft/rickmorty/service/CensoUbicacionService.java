package cl.ufro.isoft.rickmorty.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.ufro.isoft.rickmorty.client.RickAndMortyClient;
import cl.ufro.isoft.rickmorty.dto.CensoUbicacionDto;
import cl.ufro.isoft.rickmorty.dto.EstadoResidentesDto;
import cl.ufro.isoft.rickmorty.exception.RecursoNoEncontradoException;
import cl.ufro.isoft.rickmorty.model.Personaje;
import cl.ufro.isoft.rickmorty.model.Ubicacion;

/** Desafío 3: censo de los residentes de una ubicación según su status. */
@Service
public class CensoUbicacionService {

	private final RickAndMortyClient cliente;

	public CensoUbicacionService(RickAndMortyClient cliente) {
		this.cliente = cliente;
	}

	public CensoUbicacionDto censo(int id) {
		Ubicacion ubicacion = cliente.ubicacion(id)
			.orElseThrow(() -> new RecursoNoEncontradoException("Ubicación '" + id + "' no encontrada"));

		List<String> urls = ubicacion.residents() == null ? List.of() : ubicacion.residents();
		// Los residentes vienen como URLs (.../api/character/38): se piden todos juntos en una sola petición
		List<Integer> ids = urls.stream().map(url -> Integer.valueOf(url.substring(url.lastIndexOf('/') + 1))).toList();
		List<Personaje> residentes = cliente.personajes(ids);

		EstadoResidentesDto estados = new EstadoResidentesDto(contar(residentes, "Alive"), contar(residentes, "Dead"),
				contar(residentes, "unknown"));
		return new CensoUbicacionDto(ubicacion.id(), ubicacion.name(), ubicacion.type(), ubicacion.dimension(),
				urls.size(), estados);
	}

	private static long contar(List<Personaje> residentes, String status) {
		return residentes.stream().filter(p -> status.equals(p.status())).count();
	}

}
