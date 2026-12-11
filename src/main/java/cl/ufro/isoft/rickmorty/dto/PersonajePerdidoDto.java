package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/** Un elemento de la respuesta de GET /characters/lost. */
@JsonPropertyOrder({ "id", "nombre", "genero", "ubicacion_actual", "episodios" })
public record PersonajePerdidoDto(int id, String nombre, String genero,
		@JsonProperty("ubicacion_actual") String ubicacionActual, int episodios) {
}
