package model;

/**
 * Contrato común para las entidades que se pueden registrar y mostrar.
 * Lo implementan Cliente, Guia, Vehiculo y ColaboradorExterno, por eso
 * todas caben en una misma lista de tipo Registrable (polimorfismo).
 */
public interface Registrable {
    // Registra la entidad (aquí avisa por pantalla) y no devuelve nada
    void registrar();

    // Devuelve los datos como texto, para poder mostrarlos en consola o en ventanas
    String mostrarDatos();
}
