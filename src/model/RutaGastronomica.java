package model;

/**
 * Servicio turístico de tipo ruta gastronómica: agrega el número de paradas.
 */
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public String toString() {
        return "Ruta Gastronómica: " + super.toString() + " | Paradas: " + numeroDeParadas;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // primero lo común (nombre y horas)
        System.out.println("   Ruta Gastronómica | Paradas: " + numeroDeParadas);
    }
}
