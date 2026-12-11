package cl.ufro.isoft.rickmorty.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ApiCharacter(int id, String name, String status, String species, String gender,
                           Ref location, List<String> episode) {}
