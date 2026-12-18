package utils;

import model.Cliente;
import model.Direccion;
import model.ExcursionCultural;
import model.Guia;
import model.PaseoLacustre;
import model.Proveedor;
import model.RutaGastronomica;
import model.ServicioTuristico;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Class LectorArchivos: lee los archivos de texto y crea los objetos del sistema
 * Cada línea se valida por separado, para que un error no detenga la carga del resto
 * @author Natalie Duchens
 */

public class LectorArchivos {

    // Lee un archivo línea por línea y retorna las líneas que no están vacías
    private static ArrayList<String> leerLineas(String ruta) {
        ArrayList<String> lineas = new ArrayList<>();

        try {
            Scanner lector = new Scanner(new File(ruta), "UTF-8");

            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
            lector.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: no se encontró el archivo " + ruta);
        }

        return lineas;
    }

    /**
     * Carga los clientes desde un archivo con el formato: rut;nombre;telefono;calle;ciudad;region;correo
     * @param ruta ruta del archivo
     * @return lista de clientes válidos
     */
    public static ArrayList<Cliente> leerClientes(String ruta) {
        ArrayList<Cliente> clientes = new ArrayList<>();

        for (String linea : leerLineas(ruta)) {
            try {
                // Separación de los datos con el punto y coma
                String[] datos = linea.split(";");
                if (datos.length != 7) {
                    throw new IllegalArgumentException("La línea tiene " + datos.length + " campos y se esperaban 7");
                }

                ValidadorRut.validar(datos[0]);

                // Creación de los objetos (composición de Direccion)
                Direccion direccion = new Direccion(datos[3], datos[4], datos[5]);
                clientes.add(new Cliente(datos[0], datos[1], datos[2], direccion, datos[6]));

            } catch (RutInvalidoException | IllegalArgumentException e) {
                System.out.println("Línea omitida (" + e.getMessage() + "): " + linea);
            }
        }

        return clientes;
    }

    /**
     * Carga los guías desde un archivo con el formato: rut;nombre;telefono;calle;ciudad;region;especialidad
     * @param ruta ruta del archivo
     * @return lista de guías válidos
     */
    public static ArrayList<Guia> leerGuias(String ruta) {
        ArrayList<Guia> guias = new ArrayList<>();

        for (String linea : leerLineas(ruta)) {
            try {
                String[] datos = linea.split(";");
                if (datos.length != 7) {
                    throw new IllegalArgumentException("La línea tiene " + datos.length + " campos y se esperaban 7");
                }

                ValidadorRut.validar(datos[0]);

                Direccion direccion = new Direccion(datos[3], datos[4], datos[5]);
                guias.add(new Guia(datos[0], datos[1], datos[2], direccion, datos[6]));

            } catch (RutInvalidoException | IllegalArgumentException e) {
                System.out.println("Línea omitida (" + e.getMessage() + "): " + linea);
            }
        }

        return guias;
    }

    /**
     * Carga los proveedores desde un archivo con el formato: rut;nombre;telefono;calle;ciudad;region;servicio
     * @param ruta ruta del archivo
     * @return lista de proveedores válidos
     */
    public static ArrayList<Proveedor> leerProveedores(String ruta) {
        ArrayList<Proveedor> proveedores = new ArrayList<>();

        for (String linea : leerLineas(ruta)) {
            try {
                String[] datos = linea.split(";");
                if (datos.length != 7) {
                    throw new IllegalArgumentException("La línea tiene " + datos.length + " campos y se esperaban 7");
                }

                ValidadorRut.validar(datos[0]);

                Direccion direccion = new Direccion(datos[3], datos[4], datos[5]);
                proveedores.add(new Proveedor(datos[0], datos[1], datos[2], direccion, datos[6]));

            } catch (RutInvalidoException | IllegalArgumentException e) {
                System.out.println("Línea omitida (" + e.getMessage() + "): " + linea);
            }
        }

        return proveedores;
    }

    /**
     * Carga los servicios desde un archivo con el formato: tipo;nombre;duracion;dato
     * El tipo puede ser RUTA, PASEO o EXCURSION, y el dato depende del tipo
     * @param ruta ruta del archivo
     * @return lista de servicios válidos
     */
    public static ArrayList<ServicioTuristico> leerServicios(String ruta) {
        ArrayList<ServicioTuristico> servicios = new ArrayList<>();

        for (String linea : leerLineas(ruta)) {
            try {
                String[] datos = linea.split(";");
                if (datos.length != 4) {
                    throw new IllegalArgumentException("La línea tiene " + datos.length + " campos y se esperaban 4");
                }

                // Conversión de texto a número (si falla, lanza NumberFormatException)
                double duracion = Double.parseDouble(datos[2]);

                // Según el tipo se crea el objeto de la subclase correspondiente
                String tipo = datos[0].toUpperCase();
                if (tipo.equals("RUTA")) {
                    servicios.add(new RutaGastronomica(datos[1], duracion, Integer.parseInt(datos[3])));
                } else if (tipo.equals("PASEO")) {
                    servicios.add(new PaseoLacustre(datos[1], duracion, datos[3]));
                } else if (tipo.equals("EXCURSION")) {
                    servicios.add(new ExcursionCultural(datos[1], duracion, datos[3]));
                } else {
                    throw new IllegalArgumentException("Tipo de servicio desconocido: " + datos[0]);
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Línea omitida (" + e.getMessage() + "): " + linea);
            }
        }

        return servicios;
    }

}