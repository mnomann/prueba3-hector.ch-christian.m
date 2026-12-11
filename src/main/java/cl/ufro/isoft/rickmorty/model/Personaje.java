package cl.ufro.isoft.rickmorty.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** Personaje tal como lo entrega /api/character (solo los campos que se usan). */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Personaje(int id, String name, String status, String species, String gender, Lugar location,
		List<String> episode) {

	/** Referencia a una ubicación dentro de un personaje: { "name": ..., "url": ... }. */
	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Lugar(String name, String url) {
	}

}
