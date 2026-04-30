package cr.ac.ucenfotec.ui;

import cr.ac.ucenfotec.bl.entities.Doctor;
import cr.ac.ucenfotec.bl.entities.Paciente;
import cr.ac.ucenfotec.bl.logic.AdminSistema;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

/**
 * Clase principal del sistema.
 * Se encarga de la interacción con el usuario mediante consola.
 */
public class Main {

    static AdminSistema sistema = new AdminSistema();
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    /**
     * Método principal que inicia la ejecución del programa.
     **/
    public static void main(String[] args) throws Exception {
        menu();
    }

    /**
     * Muestra el menú principal y controla el flujo del sistema.
     */
    public static void menu() throws Exception {
        int opcion;

        do {
            mostrarMenu();
            opcion = Integer.parseInt(br.readLine());
            ejecutarOpcion(opcion);
        } while (opcion != 8);
    }

    /**
     * Imprime las opciones disponibles en el sistema.
     */
    public static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE CITAS MEDICAS ===");
        System.out.println("1. Registrar paciente");
        System.out.println("2. Listar pacientes");
        System.out.println("3. Registrar doctor");
        System.out.println("4. Listar doctores");
        System.out.println("5. Crear cita");
        System.out.println("6. Listar citas");
        System.out.println("7. Listar todas las personas");
        System.out.println("8. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    /**
     * Ejecuta la opción que el usuario selecciona.
     */
    public static void ejecutarOpcion(int opcion) throws Exception {
        switch (opcion) {
            case 1:
                registrarPaciente();
                break;
            case 2:
                listarPacientes();
                break;
            case 3:
                registrarDoctor();
                break;
            case 4:
                listarDoctores();
                break;
            case 5:
                crearCita();
                break;
            case 6:
                listarCitas();
                break;
            case 7:
                listarPersonas();
                break;
            case 8:
                System.out.println("Gracias por usar el sistema.");
                break;
            default:
                System.out.println("Opcion invalida.");
        }
    }

    /**
     * Lee texto desde consola mostrando un mensaje.
     */
    public static String leerTexto(String mensaje) throws Exception {
        System.out.print(mensaje);
        return br.readLine();
    }

    /**
     * Registra un nuevo paciente en el sistema.
     */
    public static void registrarPaciente() throws Exception {
        System.out.println("\nREGISTRAR PACIENTE");

        String nombre = leerTexto("Nombre: ");
        String cedula = leerTexto("Cedula: ");
        String telefono = leerTexto("Telefono: ");

        sistema.registrarPaciente(nombre, cedula, telefono);
        System.out.println("Paciente registrado correctamente.");
    }

    /**
     * Registra un nuevo doctor en el sistema.
     */
    public static void registrarDoctor() throws Exception {
        System.out.println("\nREGISTRAR DOCTOR");

        String nombre = leerTexto("Nombre: ");
        String codigo = leerTexto("Codigo: ");
        String especialidad = leerTexto("Especialidad: ");

        sistema.registrarDoctor(nombre, codigo, especialidad);
        System.out.println("Doctor registrado correctamente.");
    }

    /**
     * Acá crea una nueva cita médica.
     */
    public static void crearCita() throws Exception {
        System.out.println("\nCREAR CITA");

        String cedula = leerTexto("Cedula del paciente: ");
        Paciente paciente = sistema.buscarPacientePorCedula(cedula);

        if (paciente == null) {
            System.out.println("Paciente no encontrado.");
            return;
        }

        String codigo = leerTexto("Codigo del doctor: ");
        Doctor doctor = sistema.buscarDoctorPorCodigo(codigo);

        if (doctor == null) {
            System.out.println("Doctor no encontrado.");
            return;
        }

        String fechaHora = leerTexto("Fecha y hora: ");

        sistema.crearCita(paciente, doctor, fechaHora);
        System.out.println("Cita registrada correctamente.");
    }

    /**
     * Muestra la lista de los pacientes.
     */
    public static void listarPacientes() {
        System.out.println("\nLISTA DE PACIENTES");
        mostrarLista(sistema.listarPacientes(), "No hay pacientes registrados.");
    }

    /**
     * Muestra la lista de los doctores.
     */
    public static void listarDoctores() {
        System.out.println("\nLISTA DE DOCTORES");
        mostrarLista(sistema.listarDoctores(), "No hay doctores registrados.");
    }

    /**
     * Muestra la lista de citas.
     */
    public static void listarCitas() {
        System.out.println("\nLISTA DE CITAS");
        mostrarLista(sistema.listarCitas(), "No hay citas registradas.");
    }

    public static void listarPersonas() {
        System.out.println("\nLISTA DE PERSONAS");
        mostrarLista(sistema.listarPersonas(), "No hay personas registradas.");
    }

    /**
     * Método genérico para mostrar las listas
     */
    public static void mostrarLista(ArrayList<?> lista, String mensajeVacio) {
        if (lista.size() == 0) {
            System.out.println(mensajeVacio);
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println(lista.get(i));
            }
        }
    }
}
