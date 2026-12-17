package model;

/**
 * Class Reserva: representa la reserva de un servicio turístico por parte de un cliente
 * Aplica composición: una reserva tiene un Cliente y un ServicioTuristico
 * Implementa la interfaz Registrable
 * @author Natalie Duchens
 */

public class Reserva implements Registrable {

    // Atributos privados
    private String codigo;
    private Cliente cliente;             // Relación de composición con Cliente
    private ServicioTuristico servicio;  // Relación de composición con ServicioTuristico
    private int cantidadPersonas;

    // Constructor vacío
    public Reserva() {
        this.codigo = "R000";
        this.cliente = new Cliente();
        this.servicio = new ServicioTuristico();
        this.cantidadPersonas = 0;
    }

    /**
     * Constructor con parámetros
     * @param codigo código único de la reserva
     * @param cliente cliente que realiza la reserva
     * @param servicio servicio turístico reservado
     * @param cantidadPersonas cantidad de personas de la reserva
     */
    public Reserva(String codigo, Cliente cliente, ServicioTuristico servicio, int cantidadPersonas) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.servicio = servicio;
        this.cantidadPersonas = cantidadPersonas;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ServicioTuristico getServicio() {
        return servicio;
    }

    public void setServicio(ServicioTuristico servicio) {
        this.servicio = servicio;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    // Implementación del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Reserva " + codigo + " registrada para " + cliente.getNombre();
    }

    // Implementación del método mostrarDatos() de la interfaz Registrable
    @Override
    public String mostrarDatos() {
        return toString();
    }

    // Override del método toString() para mostrar la información de la reserva
    @Override
    public String toString() {
        return "[RESERVA " + codigo + "] Cliente: " + cliente.getNombre() + " | Servicio: " + servicio.getNombre()
                + " | Personas: " + cantidadPersonas;
    }

}