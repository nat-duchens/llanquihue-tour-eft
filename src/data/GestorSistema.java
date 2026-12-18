package data;

import model.Cliente;
import model.ExcursionCultural;
import model.Guia;
import model.PaseoLacustre;
import model.Persona;
import model.Proveedor;
import model.Registrable;
import model.Reserva;
import model.RutaGastronomica;
import model.ServicioTuristico;
import utils.LectorArchivos;
import utils.RutInvalidoException;
import utils.ValidadorRut;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Class GestorSistema: administra los datos y las operaciones de Llanquihue Tour
 * Carga los archivos, almacena los objetos en colecciones, registra personas y reservas,
 * y permite buscar, filtrar y generar resúmenes
 * @author Natalie Duchens
 */

public class GestorSistema {

    // Colecciones del sistema
    private ArrayList<Cliente> clientes;
    private ArrayList<Guia> guias;
    private ArrayList<Proveedor> proveedores;
    private ArrayList<ServicioTuristico> servicios;
    private ArrayList<Reserva> reservas;

    // Mapa para buscar personas directamente por su RUT
    private HashMap<String, Persona> personasPorRut;

    // Constructor: crea las colecciones y carga los datos desde los archivos
    public GestorSistema() {
        this.clientes = new ArrayList<>();
        this.guias = new ArrayList<>();
        this.proveedores = new ArrayList<>();
        this.servicios = new ArrayList<>();
        this.reservas = new ArrayList<>();
        this.personasPorRut = new HashMap<>();
        cargarDatos();
    }

    // Carga los archivos de resources y almacena los objetos en las colecciones
    private void cargarDatos() {
        for (Cliente c : LectorArchivos.leerClientes("resources/clientes.txt")) {
            if (indexarPersona(c)) {
                clientes.add(c);
            } else {
                System.out.println("Cliente omitido (RUT duplicado): " + c.getRut());
            }
        }

        for (Guia g : LectorArchivos.leerGuias("resources/guias.txt")) {
            if (indexarPersona(g)) {
                guias.add(g);
            } else {
                System.out.println("Guía omitido (RUT duplicado): " + g.getRut());
            }
        }

        for (Proveedor p : LectorArchivos.leerProveedores("resources/proveedores.txt")) {
            if (indexarPersona(p)) {
                proveedores.add(p);
            } else {
                System.out.println("Proveedor omitido (RUT duplicado): " + p.getRut());
            }
        }

        servicios.addAll(LectorArchivos.leerServicios("resources/servicios.txt"));
    }

    // Quita los puntos y pasa a mayúscula, para que 12.345.678-5 y 12345678-5 sean el mismo RUT
    private String normalizarRut(String rut) {
        return rut.trim().replace(".", "").toUpperCase();
    }

    // Agrega la persona al mapa; retorna false si el RUT ya existe
    private boolean indexarPersona(Persona persona) {
        String clave = normalizarRut(persona.getRut());
        if (personasPorRut.containsKey(clave)) {
            return false;
        }
        personasPorRut.put(clave, persona);
        return true;
    }

    /**
     * Registra una persona (cliente, guía o proveedor) validando su RUT y evitando duplicados
     * @param persona persona a registrar
     * @return mensaje de confirmación del registro
     * @throws RutInvalidoException si el RUT no es válido
     */
    public String registrarPersona(Persona persona) throws RutInvalidoException {
        // Validación del RUT (lanza RutInvalidoException si no es válido)
        ValidadorRut.validar(persona.getRut());
        persona.setRut(normalizarRut(persona.getRut()));

        // Control de duplicados
        if (!indexarPersona(persona)) {
            throw new IllegalArgumentException("Ya existe una persona registrada con el RUT " + persona.getRut());
        }

        // Se agrega a la lista que corresponde según el tipo real del objeto
        if (persona instanceof Cliente) {
            clientes.add((Cliente) persona);
        } else if (persona instanceof Guia) {
            guias.add((Guia) persona);
        } else if (persona instanceof Proveedor) {
            proveedores.add((Proveedor) persona);
        }

        // Llamada polimórfica: cada tipo de persona entrega su propio mensaje
        return persona.registrar();
    }

    /**
     * Busca una persona por su RUT usando el mapa
     * @param rut RUT a buscar
     * @return la persona encontrada, o null si no existe
     */
    public Persona buscarPersona(String rut) {
        return personasPorRut.get(normalizarRut(rut));
    }

    /**
     * Crea una reserva que une a un cliente con un servicio turístico
     * @param cliente cliente que reserva
     * @param servicio servicio reservado
     * @param cantidadPersonas cantidad de personas de la reserva
     * @return la reserva creada
     */
    public Reserva crearReserva(Cliente cliente, ServicioTuristico servicio, int cantidadPersonas) {
        if (cantidadPersonas <= 0) {
            throw new IllegalArgumentException("La cantidad de personas debe ser mayor a cero");
        }

        // Código automático: R001, R002, R003...
        String codigo = "R" + String.format("%03d", reservas.size() + 1);
        Reserva reserva = new Reserva(codigo, cliente, servicio, cantidadPersonas);
        reservas.add(reserva);
        return reserva;
    }

    /**
     * Filtra los servicios cuyo nombre contiene un texto (sobrecarga 1: por nombre)
     * @param texto texto a buscar en el nombre
     * @return lista de servicios que coinciden
     */
    public ArrayList<ServicioTuristico> filtrarServicios(String texto) {
        ArrayList<ServicioTuristico> resultado = new ArrayList<>();
        for (ServicioTuristico s : servicios) {
            if (s.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(s);
            }
        }
        return resultado;
    }

    /**
     * Filtra los servicios cuya duración no supera un máximo de horas (sobrecarga 2: por duración)
     * @param duracionMaxima duración máxima en horas
     * @return lista de servicios que cumplen la condición
     */
    public ArrayList<ServicioTuristico> filtrarServicios(double duracionMaxima) {
        ArrayList<ServicioTuristico> resultado = new ArrayList<>();
        for (ServicioTuristico s : servicios) {
            if (s.getDuracionHoras() <= duracionMaxima) {
                resultado.add(s);
            }
        }
        return resultado;
    }

    /**
     * Busca las reservas de un cliente según su RUT
     * @param rut RUT del cliente
     * @return lista de reservas del cliente
     */
    public ArrayList<Reserva> reservasDeCliente(String rut) {
        ArrayList<Reserva> resultado = new ArrayList<>();
        String rutNormalizado = normalizarRut(rut);
        for (Reserva r : reservas) {
            if (normalizarRut(r.getCliente().getRut()).equals(rutNormalizado)) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    /**
     * Retorna la lista de servicios turísticos
     * @return lista de servicios
     */
    public ArrayList<ServicioTuristico> getServicios() {
        return servicios;
    }

    // Reúne todas las entidades en una sola colección de la interfaz Registrable
    private ArrayList<Registrable> obtenerTodos() {
        ArrayList<Registrable> todos = new ArrayList<>();
        todos.addAll(clientes);
        todos.addAll(guias);
        todos.addAll(proveedores);
        todos.addAll(servicios);
        todos.addAll(reservas);
        return todos;
    }

    /**
     * Genera el listado de todas las entidades (polimorfismo: cada una muestra sus propios datos)
     * @return texto con una línea por entidad
     */
    public String generarListado() {
        StringBuilder sb = new StringBuilder("=== LISTADO GENERAL ===\n\n");

        // Recorrido polimórfico: mostrarDatos() se ejecuta según el tipo real de cada objeto
        for (Registrable item : obtenerTodos()) {
            sb.append(item.mostrarDatos()).append("\n");
        }

        return sb.toString();
    }

    /**
     * Genera un resumen con totales, usando instanceof para aplicar lógica distinta según el tipo
     * @return texto con el resumen del sistema
     */
    public String generarResumen() {
        int cantClientes = 0;
        int cantGuias = 0;
        int cantProveedores = 0;
        int proveedoresTransporte = 0;
        int cantRutas = 0;
        int totalParadas = 0;
        int cantPaseos = 0;
        double horasNavegacion = 0;
        int cantExcursiones = 0;
        int cantReservas = 0;
        int personasReservadas = 0;

        for (Registrable item : obtenerTodos()) {
            // Se identifica el tipo real de cada objeto con instanceof
            if (item instanceof Cliente) {
                cantClientes++;
            } else if (item instanceof Guia) {
                cantGuias++;
            } else if (item instanceof Proveedor) {
                cantProveedores++;
                Proveedor proveedor = (Proveedor) item;
                if (proveedor.getServicio().equalsIgnoreCase("Transporte")) {
                    proveedoresTransporte++;
                }
            } else if (item instanceof RutaGastronomica) {
                cantRutas++;
                totalParadas += ((RutaGastronomica) item).getNumeroDeParadas();
            } else if (item instanceof PaseoLacustre) {
                cantPaseos++;
                horasNavegacion += ((PaseoLacustre) item).getDuracionHoras();
            } else if (item instanceof ExcursionCultural) {
                cantExcursiones++;
            } else if (item instanceof Reserva) {
                cantReservas++;
                personasReservadas += ((Reserva) item).getCantidadPersonas();
            }
        }

        StringBuilder sb = new StringBuilder("=== RESUMEN DEL SISTEMA ===\n\n");
        sb.append("PERSONAS\n");
        sb.append("Clientes: ").append(cantClientes).append("\n");
        sb.append("Guías: ").append(cantGuias).append("\n");
        sb.append("Proveedores: ").append(cantProveedores).append(" (de transporte: ").append(proveedoresTransporte).append(")\n\n");
        sb.append("SERVICIOS\n");
        sb.append("Rutas gastronómicas: ").append(cantRutas).append(" (paradas totales: ").append(totalParadas).append(")\n");
        sb.append("Paseos lacustres: ").append(cantPaseos).append(" (horas de navegación: ").append(horasNavegacion).append(")\n");
        sb.append("Excursiones culturales: ").append(cantExcursiones).append("\n\n");
        sb.append("RESERVAS\n");
        sb.append("Total de reservas: ").append(cantReservas).append(" (personas reservadas: ").append(personasReservadas).append(")");

        return sb.toString();
    }

}