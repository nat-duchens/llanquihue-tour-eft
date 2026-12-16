package model;

/**
 * Interface Registrable: contrato común para las entidades de Llanquihue Tour
 * Toda clase que la implemente debe definir los métodos registrar() y mostrarDatos()
 * @author Natalie Duchens
 */

public interface Registrable {

    // Retorna un mensaje de confirmación del registro de la entidad
    String registrar();

    // Retorna los datos de la entidad en formato de texto
    String mostrarDatos();

}