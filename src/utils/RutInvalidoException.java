package utils;

/**
 * Class RutInvalidoException: excepción personalizada para RUT con formato o dígito verificador incorrecto
 * Se lanza desde ValidadorRut cuando un RUT no es válido
 * @author Natalie Duchens
 */

public class RutInvalidoException extends Exception {

    /**
     * Constructor con mensaje
     * @param mensaje descripción del motivo por el cual el RUT no es válido
     */
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }

}