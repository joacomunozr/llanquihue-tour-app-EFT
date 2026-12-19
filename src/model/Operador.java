package model;

/**
 * Empresa que opera los servicios (por ejemplo, la agencia Llanquihue Tour).
 * Los recursos de la agencia (guías, vehículos, colaboradores) tienen un Operador.
 */
public class Operador {
    private String nombre;
    private String ubicacion;
    private String numero;

    // Constructor vacío y constructor completo: es sobrecarga de constructores
    public Operador() {}

    public Operador(String nombre, String ubicacion, String numero) {
        setNombre(nombre); // pasa por el setter para validar
        this.ubicacion = ubicacion;
        this.numero = numero;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del operador no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Ubicación: " + ubicacion + ", Número: " + numero;
    }
}
