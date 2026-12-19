package model;

/**
 * Clase base de los recursos de la agencia: guías, vehículos y colaboradores externos.
 * Guarda lo que todos tienen en común: un nombre y el operador al que pertenecen.
 */
public class RecursoAgencia {
    private String nombre;
    private Operador operador; // composición: el recurso "tiene un" operador

    public RecursoAgencia(String nombre, Operador operador) {
        setNombre(nombre);
        setOperador(operador);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public Operador getOperador() { return operador; }
    public void setOperador(Operador operador) {
        if (operador == null) {
            throw new IllegalArgumentException("El operador no puede ser nulo.");
        }
        this.operador = operador;
    }

    // Las clases hijas reutilizan este texto con super.toString()
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Operador: [" + operador + "]";
    }
}
