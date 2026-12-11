package cl.ufro.isoft.rickmorty.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record EpisodePage(Info info, List<ApiEpisode> results) {}
