package model;

/**
 * Servicio turístico de tipo excursión cultural: agrega el lugar histórico que se visita.
 */
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public String toString() {
        return "Excursión Cultural: " + super.toString() + " | Lugar histórico: " + lugarHistorico;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); // primero lo común (nombre y horas)
        System.out.println("   Excursión Cultural | Lugar histórico: " + lugarHistorico);
    }
}
