package cl.ufro.isoft.rickmorty.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import cl.ufro.isoft.rickmorty.dto.CensoUbicacionDto;
import cl.ufro.isoft.rickmorty.service.CensoUbicacionService;

/** Desafío 3: Censo de Ubicación. */
@RestController
public class CensoUbicacionController {

	private final CensoUbicacionService service;

	public CensoUbicacionController(CensoUbicacionService service) {
		this.service = service;
	}

	@GetMapping("/locations/{id}/census")
	public CensoUbicacionDto censo(@PathVariable int id) {
		return service.censo(id);
	}

}
