package model;

/**
 * Class ServicioTuristico: superclase que representa un servicio turístico de Llanquihue Tour
 * Almacena los atributos comunes: nombre y duración en horas
 * Implementa la interfaz Registrable
 * @author Natalie Duchens
 */

public class ServicioTuristico implements Registrable {

    // Atributos privados
    private String nombre;
    private double duracionHoras;

    // Constructor vacío
    public ServicioTuristico() {
        this.nombre = "Sin Nombre";
        this.duracionHoras = 0.0;
    }

    /**
     * Constructor con parámetros
     * @param nombre nombre del servicio
     * @param duracionHoras duración del servicio en horas
     */
    public ServicioTuristico(String nombre, double duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    // Implementación del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Servicio registrado: " + nombre;
    }

    // Implementación del método mostrarDatos() de la interfaz Registrable
    @Override
    public String mostrarDatos() {
        return toString();
    }

    // Override del método toString() para mostrar la información del servicio
    @Override
    public String toString() {
        return "Servicio: " + nombre + " | Duración: " + duracionHoras + " hrs";
    }

}