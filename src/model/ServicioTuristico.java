package model;

/**
 * Clase base de los servicios turísticos (rutas, paseos y excursiones).
 * Las subclases sobrescriben toString() y mostrarInformacion() con @Override.
 */
public class ServicioTuristico {
    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    @Override
    public String toString() {
        return "Servicio: " + nombre + " (" + duracionHoras + " hrs)";
    }

    // Imprime la información básica; las subclases llaman a este método con super y agregan lo suyo
    public void mostrarInformacion() {
        System.out.println("Servicio: " + nombre + " (" + duracionHoras + " hrs)");
    }
}
