package model;

/**
 * Reserva de un cliente en un tour. Es un ejemplo de composición:
 * la reserva "tiene un" Cliente y "tiene un" Tour.
 */
public class Reserva {
    private Cliente cliente;
    private Tour tour;
    private int cantidadPersonas;

    public Reserva(Cliente cliente, Tour tour, int cantidadPersonas) throws DatoInvalidoException {
        this.cliente = cliente;
        this.tour = tour;
        setCantidadPersonas(cantidadPersonas);
    }

    public Cliente getCliente() { return cliente; }
    public Tour getTour() { return tour; }
    public int getCantidadPersonas() { return cantidadPersonas; }
    public void setCantidadPersonas(int cantidadPersonas) throws DatoInvalidoException {
        if (cantidadPersonas <= 0) {
            throw new DatoInvalidoException("La cantidad de personas debe ser mayor que cero.");
        }
        this.cantidadPersonas = cantidadPersonas;
    }

    // Total = precio del tour por la cantidad de personas
    public double calcularTotal() {
        return tour.getPrecio() * cantidadPersonas;
    }

    @Override
    public String toString() {
        return "Reserva de " + cliente.getNombre() + " | Tour: " + tour.getNombre() + " | Personas: " + cantidadPersonas + " | Total: $" + calcularTotal();
    }
}
