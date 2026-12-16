package model;

/**
 * Class Guia: representa a un guía turístico de Llanquihue Tour
 * Herencia: hereda atributos y métodos de la clase Persona
 * @author Natalie Duchens
 */

public class Guia extends Persona {

    // Atributo propio de la subclase
    private String especialidad;

    // Constructor vacío
    public Guia() {
        super(); // Llamada al constructor de la clase padre (Persona)
        this.especialidad = "Sin Especialidad";
    }

    /**
     * Constructor con parámetros
     * @param rut RUT del guía
     * @param nombre nombre completo
     * @param telefono teléfono de contacto
     * @param direccion dirección del guía
     * @param especialidad especialidad del guía
     */
    public Guia(String rut, String nombre, String telefono, Direccion direccion, String especialidad) {
        super(rut, nombre, telefono, direccion); // Llama al constructor de la clase Persona
        this.especialidad = especialidad;
    }

    // Getters y Setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    // Override del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Guía registrado: " + getNombre();
    }

    // Override del método toString() para mostrar la información del guía
    @Override
    public String toString() {
        return "[GUÍA] " + super.toString() + " | Especialidad: " + especialidad;
    }

}