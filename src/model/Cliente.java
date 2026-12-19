package model;

/**
 * Cliente de la agencia. Hereda nombre y RUT de Persona y agrega el correo.
 * Implementa Registrable, así que puede guardarse en una List<Registrable>.
 */
public class Cliente extends Persona implements Registrable {
    private String correo;

    public Cliente(String nombre, String rut, String correo) throws DatoInvalidoException {
        super(nombre, rut); // Persona valida nombre y RUT
        this.correo = correo;
    }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    // toString reutiliza el texto del padre y agrega solo lo propio
    @Override
    public String toString() {
        return super.toString() + " | Correo: " + correo;
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado: " + getNombre());
    }

    @Override
    public String mostrarDatos() {
        return "Cliente: " + getNombre() + " | RUT: " + getRut() + " | Correo: " + correo;
    }
}
