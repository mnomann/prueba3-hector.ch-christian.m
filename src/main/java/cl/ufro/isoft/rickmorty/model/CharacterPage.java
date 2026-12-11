package cl.ufro.isoft.rickmorty.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CharacterPage(Info info, List<ApiCharacter> results) {}
