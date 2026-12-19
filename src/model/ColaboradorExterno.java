package model;

/**
 * Colaborador externo de la agencia (por ejemplo, un proveedor de servicios).
 * Hereda nombre y operador de RecursoAgencia y agrega su número y su especialidad.
 */
public class ColaboradorExterno extends RecursoAgencia implements Registrable {
    private String numero;
    private String especialidad;

    public ColaboradorExterno(String nombre, Operador operador, String numero, String especialidad) {
        super(nombre, operador);
        this.numero = numero;
        setEspecialidad(especialidad);
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad no puede estar vacía.");
        }
        this.especialidad = especialidad;
    }

    @Override
    public void registrar() {
        System.out.println("Colaborador registrado: " + getNombre());
    }

    @Override
    public String mostrarDatos() {
        return "Colaborador Externo: " + getNombre() + " | Especialidad: " + especialidad + " | Número: " + numero;
    }

    @Override
    public String toString() {
        return super.toString() + ", Número: " + numero + ", Especialidad: " + especialidad;
    }
}
