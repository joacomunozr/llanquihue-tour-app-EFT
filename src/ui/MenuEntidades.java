package ui;

import data.GestorEntidades;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import model.ColaboradorExterno;
import model.Guia;
import model.Operador;
import model.Vehiculo;

/**
 * Menú gráfico (JOptionPane) para registrar guías, vehículos y colaboradores externos.
 * Se abre desde la opción 6 del menú de consola (app.Main).
 */
public class MenuEntidades {

    // static: todos los métodos comparten la misma lista y el mismo operador
    private static final GestorEntidades gestor = new GestorEntidades();
    private static final Operador operador = new Operador("Llanquihue Tour", "Puerto Varas", "652000000");

    // Ventana "madre" invisible y siempre al frente: las ventanas que cuelgan de ella
    // se abren por delante de NetBeans en vez de quedar escondidas detrás.
    private static final JFrame padre = new JFrame();

    static {
        padre.setAlwaysOnTop(true);
    }

    // Menú principal: se repite hasta que el usuario elige Salir o cierra la ventana
    public static void iniciar() {
        String[] opciones = {"Guía", "Vehículo", "Colaborador", "Ver todos", "Salir"};
        int eleccion;
        do {
            eleccion = JOptionPane.showOptionDialog(padre, "¿Qué quieres hacer?", "Llanquihue Tour",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
            if (eleccion == 0) {
                registrarGuia();
            } else if (eleccion == 1) {
                registrarVehiculo();
            } else if (eleccion == 2) {
                registrarColaborador();
            } else if (eleccion == 3) {
                mostrarTodos();
            }
        } while (eleccion >= 0 && eleccion <= 3); // Salir (4) o la X (-1) terminan
        padre.dispose(); // libera la ventana madre para que el programa pueda terminar
    }

    // Validación por campo

    // Pide un texto y lo vuelve a pedir mientras venga vacío.
    // Si el usuario aprieta Cancelar, devuelve null.
    private static String pedirTexto(String mensaje) {
        String texto = JOptionPane.showInputDialog(padre, mensaje);
        while (texto != null && texto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(padre, "Este campo no puede estar vacío.");
            texto = JOptionPane.showInputDialog(padre, mensaje);
        }
        return texto;
    }

    // Pide un número entero mayor que cero y lo vuelve a pedir hasta que sea válido.
    // Si el usuario aprieta Cancelar, devuelve null.
    // Devuelve Integer (no int) porque un int no puede ser null.
    private static Integer pedirEntero(String mensaje) {
        while (true) { // se repite hasta que un return lo saque
            String texto = JOptionPane.showInputDialog(padre, mensaje);
            if (texto == null) {
                return null;
            }
            try {
                int numero = Integer.parseInt(texto.trim());
                if (numero > 0) {
                    return numero;
                }
                JOptionPane.showMessageDialog(padre, "Debe ser un número mayor que cero.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(padre, "Debe ser un número.");
            }
        }
    }

    // Formularios de registro
    // return; corta el método si el usuario cancela, sin guardar nada a medias

    private static void registrarGuia() {
        String nombre = pedirTexto("Nombre del guía:");
        if (nombre == null) { cancelado(); return; }
        String numero = pedirTexto("Número de contacto:");
        if (numero == null) { cancelado(); return; }
        try {
            gestor.agregar(new Guia(nombre, numero, operador));
            JOptionPane.showMessageDialog(padre, "Guía registrado.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(padre, e.getMessage());
        }
    }

    private static void registrarVehiculo() {
        String nombre = pedirTexto("Nombre o modelo del vehículo:");
        if (nombre == null) { cancelado(); return; }
        String placa = pedirTexto("Placa:");
        if (placa == null) { cancelado(); return; }
        Integer capacidad = pedirEntero("Capacidad de pasajeros:");
        if (capacidad == null) { cancelado(); return; }
        try {
            gestor.agregar(new Vehiculo(nombre, operador, placa, capacidad));
            JOptionPane.showMessageDialog(padre, "Vehículo registrado.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(padre, e.getMessage());
        }
    }

    private static void registrarColaborador() {
        String nombre = pedirTexto("Nombre del colaborador:");
        if (nombre == null) { cancelado(); return; }
        String numero = pedirTexto("Número de contacto:");
        if (numero == null) { cancelado(); return; }
        String especialidad = pedirTexto("Especialidad:");
        if (especialidad == null) { cancelado(); return; }
        try {
            gestor.agregar(new ColaboradorExterno(nombre, operador, numero, especialidad));
            JOptionPane.showMessageDialog(padre, "Colaborador registrado.");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(padre, e.getMessage());
        }
    }

    private static void cancelado() {
        JOptionPane.showMessageDialog(padre, "Registro cancelado.");
    }
    
    // Ver todos
    private static void mostrarTodos() {
        if (gestor.getEntidades().isEmpty()) {
            JOptionPane.showMessageDialog(padre, "Aún no hay registros.");
        } else {
            JOptionPane.showMessageDialog(padre, gestor.listarTodo());
        }
    }
}