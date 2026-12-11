package cl.ufro.isoft.rickmorty.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.ufro.isoft.rickmorty.dto.PersonajePerdidoDto;
import cl.ufro.isoft.rickmorty.service.PersonajesPerdidosService;

/** Desafío 1: Personajes Perdidos. */
@RestController
public class PersonajesPerdidosController {

	private final PersonajesPerdidosService service;

	public PersonajesPerdidosController(PersonajesPerdidosService service) {
		this.service = service;
	}

	@GetMapping("/characters/lost")
	public List<PersonajePerdidoDto> personajesPerdidos() {
		return service.personajesPerdidos();
	}

}
