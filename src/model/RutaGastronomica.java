package model;

/**
 * Class RutaGastronomica: representa una ruta gastronómica de Llanquihue Tour
 * Herencia: hereda nombre y duración de la clase ServicioTuristico
 * @author Natalie Duchens
 */

public class RutaGastronomica extends ServicioTuristico {

    // Atributo propio de la subclase
    private int numeroDeParadas;

    // Constructor vacío
    public RutaGastronomica() {
        super(); // Llamada al constructor de la clase padre (ServicioTuristico)
        this.numeroDeParadas = 0;
    }

    /**
     * Constructor con parámetros
     * @param nombre nombre de la ruta
     * @param duracionHoras duración de la ruta en horas
     * @param numeroDeParadas cantidad de paradas de degustación
     */
    public RutaGastronomica(String nombre, double duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras); // Llama al constructor de la clase ServicioTuristico
        this.numeroDeParadas = numeroDeParadas;
    }

    // Getters y Setters
    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    // Override del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Ruta gastronómica registrada: " + getNombre();
    }

    // Override del método toString() para mostrar la información de la ruta
    @Override
    public String toString() {
        return "[RUTA GASTRONÓMICA] " + super.toString() + " | Paradas: " + numeroDeParadas;
    }

}