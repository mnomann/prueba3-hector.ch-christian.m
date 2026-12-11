package cl.ufro.isoft.rickmorty.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** Ubicación tal como la entrega /api/location/{id}; residents son URLs de personajes. */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Ubicacion(int id, String name, String type, String dimension, List<String> residents) {
}
