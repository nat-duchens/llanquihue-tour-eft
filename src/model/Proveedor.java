package model;

/**
 * Class Proveedor: representa a un proveedor de servicios de Llanquihue Tour
 * Herencia: hereda atributos y métodos de la clase Persona
 * @author Natalie Duchens
 */

public class Proveedor extends Persona {

    // Atributo propio de la subclase
    private String servicio;

    // Constructor vacío
    public Proveedor() {
        super(); // Llamada al constructor de la clase padre (Persona)
        this.servicio = "Sin Servicio";
    }

    /**
     * Constructor con parámetros
     * @param rut RUT del proveedor
     * @param nombre nombre o razón social
     * @param telefono teléfono de contacto
     * @param direccion dirección del proveedor
     * @param servicio tipo de servicio que ofrece (por ejemplo, Transporte o Alojamiento)
     */
    public Proveedor(String rut, String nombre, String telefono, Direccion direccion, String servicio) {
        super(rut, nombre, telefono, direccion); // Llama al constructor de la clase Persona
        this.servicio = servicio;
    }

    // Getters y Setters
    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    // Override del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Proveedor registrado: " + getNombre();
    }

    // Override del método toString() para mostrar la información del proveedor
    @Override
    public String toString() {
        return "[PROVEEDOR] " + super.toString() + " | Servicio: " + servicio;
    }

}