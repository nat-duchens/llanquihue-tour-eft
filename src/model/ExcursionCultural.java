package model;

/**
 * Class ExcursionCultural: representa una excursión cultural de Llanquihue Tour
 * Herencia: hereda nombre y duración de la clase ServicioTuristico
 * @author Natalie Duchens
 */

public class ExcursionCultural extends ServicioTuristico {

    // Atributo propio de la subclase
    private String lugarHistorico;

    // Constructor vacío
    public ExcursionCultural() {
        super(); // Llamada al constructor de la clase padre (ServicioTuristico)
        this.lugarHistorico = "Sin Lugar";
    }

    /**
     * Constructor con parámetros
     * @param nombre nombre de la excursión
     * @param duracionHoras duración de la excursión en horas
     * @param lugarHistorico lugar histórico que se visita
     */
    public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras); // Llama al constructor de la clase ServicioTuristico
        this.lugarHistorico = lugarHistorico;
    }

    // Getters y Setters
    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    // Override del método registrar() de la interfaz Registrable
    @Override
    public String registrar() {
        return "Excursión cultural registrada: " + getNombre();
    }

    // Override del método toString() para mostrar la información de la excursión
    @Override
    public String toString() {
        return "[EXCURSIÓN CULTURAL] " + super.toString() + " | Lugar: " + lugarHistorico;
    }

}