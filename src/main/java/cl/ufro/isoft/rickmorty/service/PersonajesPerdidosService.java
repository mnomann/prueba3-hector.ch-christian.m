package cl.ufro.isoft.rickmorty.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

import org.springframework.stereotype.Service;

import cl.ufro.isoft.rickmorty.client.RickAndMortyClient;
import cl.ufro.isoft.rickmorty.dto.PersonajePerdidoDto;
import cl.ufro.isoft.rickmorty.model.Personaje;

/** Desafío 1: un personaje está perdido si su status es unknown y su species es Alien (IDs 1 al 100). */
@Service
public class PersonajesPerdidosService {

	static final int PRIMER_ID = 1;
	static final int ULTIMO_ID = 100;

	private final RickAndMortyClient cliente;

	public PersonajesPerdidosService(RickAndMortyClient cliente) {
		this.cliente = cliente;
	}

	public List<PersonajePerdidoDto> personajesPerdidos() {
		List<Integer> ids = IntStream.rangeClosed(PRIMER_ID, ULTIMO_ID).boxed().toList();
		return cliente.personajes(ids)
			.stream()
			.filter(p -> "unknown".equals(p.status()) && "Alien".equals(p.species()))
			.sorted(Comparator.comparingInt(Personaje::id))
			.map(PersonajesPerdidosService::aDto)
			.toList();
	}

	private static PersonajePerdidoDto aDto(Personaje p) {
		String ubicacion = p.location() == null ? null : p.location().name();
		int episodios = p.episode() == null ? 0 : p.episode().size();
		return new PersonajePerdidoDto(p.id(), p.name(), p.gender(), ubicacion, episodios);
	}

}
