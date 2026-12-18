package utils;

/**
 * Class ValidadorRut: valida el formato y el dígito verificador de un RUT chileno
 * Lanza una RutInvalidoException cuando el RUT no es válido
 * @author Natalie Duchens
 */

public class ValidadorRut {

    /**
     * Valida un RUT con el formato 12345678-5 (se aceptan puntos y se ignora mayúscula o minúscula)
     * @param rut RUT a validar
     * @throws RutInvalidoException si el RUT está vacío, tiene formato incorrecto o su dígito verificador no coincide
     */
    public static void validar(String rut) throws RutInvalidoException {
        // Se valida que el RUT no sea nulo ni esté vacío
        if (rut == null || rut.trim().isEmpty()) {
            throw new RutInvalidoException("El RUT no puede estar vacío");
        }

        // Se eliminan los puntos y se pasa a mayúscula (por la K)
        String limpio = rut.trim().replace(".", "").toUpperCase();

        // Se valida el formato: 7 u 8 dígitos, un guion y un dígito o K
        if (!limpio.matches("\\d{7,8}-[0-9K]")) {
            throw new RutInvalidoException("El RUT " + rut + " no tiene un formato válido (ejemplo: 12345678-5)");
        }

        // Se separa el número del dígito verificador
        String numero = limpio.substring(0, limpio.length() - 2);
        char digitoIngresado = limpio.charAt(limpio.length() - 1);

        // Se compara con el dígito verificador calculado
        if (calcularDigito(numero) != digitoIngresado) {
            throw new RutInvalidoException("El dígito verificador del RUT " + rut + " es incorrecto");
        }
    }

    // Calcula el dígito verificador con el método del módulo 11
    private static char calcularDigito(String numero) {
        int suma = 0;
        int multiplicador = 2;

        // Se recorre el número de derecha a izquierda, multiplicando por 2, 3, 4, 5, 6, 7, 2, 3...
        for (int i = numero.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(numero.charAt(i)) * multiplicador;
            if (multiplicador == 7) {
                multiplicador = 2;
            } else {
                multiplicador++;
            }
        }

        int resto = 11 - (suma % 11);
        if (resto == 11) {
            return '0';
        }
        if (resto == 10) {
            return 'K';
        }
        return (char) ('0' + resto);
    }

}