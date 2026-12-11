package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/** Respuesta de GET /locations/{id}/census. */
@JsonPropertyOrder({ "id", "nombre", "tipo", "dimension", "total_residentes", "estado_residentes" })
public record CensoUbicacionDto(int id, String nombre, String tipo, String dimension,
		@JsonProperty("total_residentes") int totalResidentes,
		@JsonProperty("estado_residentes") EstadoResidentesDto estadoResidentes) {
}
