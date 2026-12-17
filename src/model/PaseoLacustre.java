package model;

/**
 * Class PaseoLacustre: representa un paseo lacustre de Llanquihue Tour
 * Herencia: hereda nombre y duración de la clase ServicioTuristico
 * @author Natalie Duchens
 */

public class PaseoLacustre extends ServicioTuristico {

    // Atributo propio de la subclase
    private String tipoEmbarcacion;

    // Constructor vacío
    public PaseoLacustre() {
        super(); // Llamada al constructor de la clase padre (ServicioTuristico)
        this.tipoEmbarcacion = "Sin Embarcación";
    }

    /**
     * Constructor con parámetros
     * @param nombre nombre del paseo
     * @param duracionHoras duración del paseo en horas
     * @param tipoEmbarcacion tipo de embarcación utilizada
     */
    public PaseoLacustre(String nombre, double duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras); // Llama al constructor de la clase ServicioTuristico
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    // Getters y Setters
    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    // Override del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Paseo lacustre registrado: " + getNombre();
    }

    // Override del método toString() para mostrar la información del paseo
    @Override
    public String toString() {
        return "[PASEO LACUSTRE] " + super.toString() + " | Embarcación: " + tipoEmbarcacion;
    }

}