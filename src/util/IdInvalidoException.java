package util;

/**
 * Indica que el ID de una entidad no es válido.
 */

public class IdInvalidoException extends IllegalArgumentException {
    public IdInvalidoException(String mensaje) {
        super(mensaje);
    }
}