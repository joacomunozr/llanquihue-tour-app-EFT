package model;

/**
 * Vehículo de la agencia. Hereda nombre y operador de RecursoAgencia
 * y agrega la placa y la capacidad de pasajeros.
 */
public class Vehiculo extends RecursoAgencia implements Registrable {
    private String placa;
    private int capacidad;

    public Vehiculo(String nombre, Operador operador, String placa, int capacidad) {
        super(nombre, operador);
        setPlaca(placa);
        setCapacidad(capacidad);
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("La placa no puede estar vacía.");
        }
        this.placa = placa;
    }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
        this.capacidad = capacidad;
    }

    @Override
    public void registrar() {
        System.out.println("Vehículo registrado: " + getNombre());
    }

    @Override
    public String mostrarDatos() {
        return "Vehículo: " + getNombre() + " | Placa: " + placa + " | Capacidad: " + capacidad;
    }

    @Override
    public String toString() {
        return super.toString() + ", Placa: " + placa + ", Capacidad: " + capacidad;
    }
}
