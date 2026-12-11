package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/** Cantidad de residentes por estado: { "Alive": n, "Dead": n, "unknown": n }. */
@JsonPropertyOrder({ "Alive", "Dead", "unknown" })
public record EstadoResidentesDto(@JsonProperty("Alive") long vivos, @JsonProperty("Dead") long muertos,
		@JsonProperty("unknown") long desconocidos) {
}
