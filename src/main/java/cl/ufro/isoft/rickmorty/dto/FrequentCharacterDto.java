package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"id", "nombre", "episodios"})
public record FrequentCharacterDto(int id, String nombre, int episodios) {}
