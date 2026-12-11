package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"codigo", "nombre", "fecha_emision", "total_personajes"})
public record EpisodeDto(String codigo, String nombre, String fecha_emision, int total_personajes) {}
