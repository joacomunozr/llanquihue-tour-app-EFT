package model;

/**
 * Servicio turístico de tipo paseo por el lago: agrega el tipo de embarcación.
 */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return "Paseo Lacustre: " + super.toString() + " | Embarcación: " + tipoEmbarcacion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // primero lo común (nombre y horas)
        System.out.println("   Paseo Lacustre | Embarcación: " + tipoEmbarcacion);
    }
}
