package model;

/**
 * Guía turístico. Hereda nombre y operador de RecursoAgencia y agrega su número de contacto.
 */
public class Guia extends RecursoAgencia implements Registrable {
    private String numero;

    public Guia(String nombre, String numero, Operador operador) {
        super(nombre, operador);
        this.numero = numero;
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    @Override
    public void registrar() {
        System.out.println("Guía registrado: " + getNombre());
    }

    @Override
    public String mostrarDatos() {
        return "Guía: " + getNombre() + " | Número: " + numero;
    }

    @Override
    public String toString() {
        return super.toString() + ", Número: " + numero;
    }
}
