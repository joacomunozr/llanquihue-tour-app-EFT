package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.DatoInvalidoException;

/**
 * Clase utilitaria que lee el archivo de clientes (.txt) y lo convierte en objetos Cliente.
 * Cada línea tiene el formato: nombre;rut;correo
 */
public class LectorClientes {

    public List<Cliente> cargarClientes(String rutaArchivo) {
        List<Cliente> clientes = new ArrayList<>();

        // try-with-resources: cierra el archivo solo, aunque haya un error
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                String[] partes = linea.split(";");
                if (partes.length != 3) {
                    System.out.println("Línea " + numeroLinea + " omitida: faltan campos.");
                    continue; // salta a la línea siguiente
                }
                try {
                    clientes.add(new Cliente(partes[0].trim(), partes[1].trim(), partes[2].trim()));
                } catch (DatoInvalidoException e) {
                    // La línea tiene un dato inválido (nombre vacío o RUT sin guion): se avisa y se sigue
                    System.out.println("Línea " + numeroLinea + " omitida: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return clientes;
    }
}
