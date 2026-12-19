package model;

/**
 * Excepción propia del proyecto: se lanza cuando un dato no cumple una regla
 * (nombre vacío, RUT sin guion, cantidad de personas menor o igual a cero).
 * Es "checked": el compilador obliga a atraparla con try/catch o a declararla con throws.
 */
public class DatoInvalidoException extends Exception {
    public DatoInvalidoException(String mensaje) {
        super(mensaje); // el mensaje se recupera después con getMessage()
    }
}
