package cl.ufro.isoft.rickmorty.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import cl.ufro.isoft.rickmorty.dto.SpeciesDominanceDto;
import cl.ufro.isoft.rickmorty.service.SpeciesDominanceService;

// Desafío 2
@RestController
public class SpeciesDominanceController {

    private final SpeciesDominanceService service;

    public SpeciesDominanceController(SpeciesDominanceService service) {
        this.service = service;
    }

    @GetMapping("/characters/species-dominance/{species}")
    public ResponseEntity<?> dominance(@PathVariable("species") String species) {
        SpeciesDominanceDto result = service.getDominance(species);
        if (result == null) {
            return ResponseEntity.status(404).body(Map.of("error", "Especie '" + species + "' no encontrada"));
        }
        return ResponseEntity.ok(result);
    }
}
