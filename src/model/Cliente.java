package model;

/**
 * Class Cliente: representa a un cliente de Llanquihue Tour
 * Herencia: hereda atributos y métodos de la clase Persona
 * @author Natalie Duchens
 */

public class Cliente extends Persona {

    // Atributo propio de la subclase
    private String correo;

    // Constructor vacío
    public Cliente() {
        super(); // Llamada al constructor de la clase padre (Persona)
        this.correo = "Sin Correo";
    }

    /**
     * Constructor con parámetros
     * @param rut RUT del cliente
     * @param nombre nombre completo
     * @param telefono teléfono de contacto
     * @param direccion dirección del cliente
     * @param correo correo electrónico del cliente
     */
    public Cliente(String rut, String nombre, String telefono, Direccion direccion, String correo) {
        super(rut, nombre, telefono, direccion); // Llama al constructor de la clase Persona
        this.correo = correo;
    }

    // Getters y Setters
    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Override del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Cliente registrado: " + getNombre();
    }

    // Override del método toString() para mostrar la información del cliente
    @Override
    public String toString() {
        return "[CLIENTE] " + super.toString() + " | Correo: " + correo;
    }

}