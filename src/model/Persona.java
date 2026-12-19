package model;

/**
 * Clase base de las personas del sistema. Por ahora la hereda Cliente.
 * Los atributos son private (encapsulamiento) y se validan en los setters
 * usando la excepción propia DatoInvalidoException.
 */
public class Persona {
    private String nombre;
    private String rut;

    // El constructor llama a los setters para que la validación se aplique desde el inicio
    public Persona(String nombre, String rut) throws DatoInvalidoException {
        setNombre(nombre);
        setRut(rut);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new DatoInvalidoException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public String getRut() { return rut; }
    public void setRut(String rut) throws DatoInvalidoException {
        // Validación: formato NNNNNNNN-D (número, guion y un dígito verificador)
        if (rut == null || !rut.contains("-")) {
            throw new DatoInvalidoException("RUT inválido: " + rut);
        }
        String[] partes = rut.split("-");
        if (partes.length != 2 || partes[1].length() != 1) {
            throw new DatoInvalidoException("RUT inválido: " + rut);
        }
        try {
            Integer.parseInt(partes[0]);
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("RUT inválido: " + rut);
        }
        this.rut = rut;
    }

    @Override
    public String toString() {
        return "Persona: " + nombre + " | RUT: " + rut;
    }
}
