package app;

import data.GestorClientes;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Cliente;
import model.DatoInvalidoException;
import model.Reserva;
import model.Tour;
import ui.MenuEntidades;
import utils.GestorDatos;
import utils.LectorClientes;

/**
 * Punto de entrada único del programa: menú de consola de Llanquihue Tour.
 * Permite cargar clientes desde un .txt, listarlos, buscarlos, filtrarlos,
 * crear reservas y abrir el menú gráfico de guías, vehículos y colaboradores.
 */
public class Main {
    public static void main(String[] args) {
        // Se declaran ANTES del do-while para que vivan durante todo el programa:
        // si estuvieran dentro, se crearían de nuevo (y vacíos) en cada vuelta.
        GestorClientes gestorClientes = new GestorClientes();
        LectorClientes lectorClientes = new LectorClientes();
        Scanner sc = new Scanner(System.in);
        List<Reserva> reservas = new ArrayList<>(); // guarda las reservas hechas durante la ejecución
        int opcion = -1; // valor inicial para que la condición del while pueda leerla

        do {
            System.out.println("\n=== Menú Llanquihue Tour ===");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Cargar clientes desde archivo");
            System.out.println("3. Ver clientes");
            System.out.println("4. Buscar cliente por RUT");
            System.out.println("5. Filtrar clientes por dominio");
            System.out.println("6. Crear una reserva");
            System.out.println("7. Ver reservas");
            System.out.println("8. Gestionar guías, vehículos y colaboradores");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            // Si el usuario escribe texto en vez de un número, parseInt lanza NumberFormatException
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
                opcion = -1; // evita repetir la opción anterior (ej: 0 cerraría el programa)
            }

            if (opcion == 1) {
                // Registrar: pide los datos; el constructor valida y puede lanzar DatoInvalidoException
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                System.out.print("RUT (ej: 12345678-5): ");
                String rut = sc.nextLine();
                System.out.print("Correo: ");
                String correo = sc.nextLine();
                try {
                    Cliente nuevo = new Cliente(nombre, rut, correo);
                    gestorClientes.agregar(nuevo);
                    System.out.println("Cliente registrado: " + nuevo.getNombre());
                } catch (DatoInvalidoException e) {
                    System.out.println("Cliente no registrado: " + e.getMessage());
                }
            } else if (opcion == 2) {
                // Cargar: el lector convierte cada línea del .txt en un Cliente
                List<Cliente> cargados = lectorClientes.cargarClientes("resources/clientes.txt");
                for (Cliente c : cargados) {
                    gestorClientes.agregar(c);
                }
                System.out.println("Clientes cargados: " + gestorClientes.getClientes().size());
            } else if (opcion == 3) {
                // Recorrer y mostrar: println(c) llama solo a toString()
                System.out.println("--- Lista de clientes ---");
                for (Cliente c : gestorClientes.getClientes()) {
                    System.out.println(c);
                }
            } else if (opcion == 4) {
                // Buscar: devuelve el cliente o null; null se compara con ==
                System.out.print("Ingrese el RUT a buscar: ");
                String rutBuscado = sc.nextLine().trim();
                Cliente encontrado = gestorClientes.buscarPorRut(rutBuscado);
                if (encontrado == null) {
                    System.out.println("No se encontró un cliente con ese RUT.");
                } else {
                    System.out.println(encontrado);
                }
            } else if (opcion == 5) {
                // Filtrar: todos los clientes cuyo correo contiene el dominio
                System.out.print("Ingrese el dominio (ej: @mail.cl): ");
                String dominio = sc.nextLine().trim();
                List<Cliente> filtrados = gestorClientes.filtrarPorDominio(dominio);
                System.out.println("Clientes encontrados: " + filtrados.size());
                for (Cliente c : filtrados) {
                    System.out.println(c);
                }
            } else if (opcion == 6) {
                // Reserva: usa un cliente ya cargado y un tour leído del archivo tours.txt
                GestorDatos gestorDatos = new GestorDatos();
                List<Tour> tours = gestorDatos.cargarTours("resources/tours.txt");

                System.out.print("RUT del cliente: ");
                Cliente clienteReserva = gestorClientes.buscarPorRut(sc.nextLine().trim());

                if (clienteReserva == null) {
                    System.out.println("No se encontró un cliente con ese RUT. Cárgalos primero con la opción 2.");
                } else {
                    for (int i = 0; i < tours.size(); i++) {
                        System.out.println((i + 1) + ". " + tours.get(i).getNombre());
                    }
                    try {
                        System.out.print("Número del tour: ");
                        int numeroTour = Integer.parseInt(sc.nextLine());
                        if (numeroTour < 1 || numeroTour > tours.size()) {
                            System.out.println("Ese número de tour no existe.");
                        } else {
                            Tour tourReserva = tours.get(numeroTour - 1); // la lista parte en 0, el menú en 1
                            System.out.print("Cantidad de personas: ");
                            int personas = Integer.parseInt(sc.nextLine());
                            Reserva reserva = new Reserva(clienteReserva, tourReserva, personas);
                            reservas.add(reserva);
                            System.out.println(reserva);
                            System.out.println("Total a pagar: " + reserva.calcularTotal());
                        }
                    } catch (DatoInvalidoException e) {
                        // la reserva se rechaza si la cantidad de personas no es válida
                        System.out.println("Reserva rechazada: " + e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Debe ingresar un número válido.");
                    }
                }
            } else if (opcion == 8) {
                // Abre el menú de ventanas (JOptionPane) de guías, vehículos y colaboradores
                MenuEntidades.iniciar();
            } else if (opcion == 7) {
                // Muestra todas las reservas guardadas en la lista
                if (reservas.isEmpty()) {
                    System.out.println("No hay reservas registradas.");
                } else {
                    for (Reserva r : reservas) {
                        System.out.println(r);
                    }
                }
            }
        } while (opcion != 0);
        // Fuera del while: se ejecuta una sola vez, cuando el usuario eligió 0
        System.out.println("Hasta luego.");
    }
}
