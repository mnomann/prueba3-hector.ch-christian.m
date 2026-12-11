package cl.ufro.isoft.rickmorty.exception;

/** El recurso pedido no existe: se responde HTTP 404. */
public class RecursoNoEncontradoException extends RuntimeException {

	public RecursoNoEncontradoException(String mensaje) {
		super(mensaje);
	}

}
