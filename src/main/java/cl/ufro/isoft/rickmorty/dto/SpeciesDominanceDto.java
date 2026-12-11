package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"especie", "total_personajes", "personaje_mas_frecuente"})
public record SpeciesDominanceDto(String especie, int total_personajes,
                                  FrequentCharacterDto personaje_mas_frecuente) {}
