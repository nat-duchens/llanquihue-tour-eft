package model;

/**
 * Class Persona: superclase que representa a cualquier persona vinculada a Llanquihue Tour
 * Implementa la interfaz Registrable y aplica composición con la clase Direccion
 * @author Natalie Duchens
 */

public class Persona implements Registrable {

    // Atributos privados
    private String rut;
    private String nombre;
    private String telefono;
    private Direccion direccion; // Relación de composición con Direccion

    // Constructor vacío
    public Persona() {
        this.rut = "00000000-0";
        this.nombre = "Sin Nombre";
        this.telefono = "+56900000000";
        this.direccion = new Direccion();
    }

    /**
     * Constructor con parámetros
     * @param rut RUT de la persona
     * @param nombre nombre completo
     * @param telefono teléfono de contacto
     * @param direccion dirección de la persona
     */
    public Persona(String rut, String nombre, String telefono, Direccion direccion) {
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // Getters y Setters
    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    // Implementación del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Persona registrada: " + nombre;
    }

    // Implementación del método mostrarDatos() de la interfaz Registrable
    @Override
    public String mostrarDatos() {
        return toString();
    }

    // Override del método toString() para mostrar la información de la persona
    @Override
    public String toString() {
        return "RUT: " + rut + " | Nombre: " + nombre + " | Teléfono: " + telefono + " | Dirección: [" + direccion.toString() + "]";
    }

}