package data;

import java.util.ArrayList;
import java.util.List;
import model.Cliente;

/**
 * Gestiona la colección de clientes (un ArrayList) con las operaciones
 * pedidas: agregar, recorrer, buscar y filtrar.
 */
public class GestorClientes {
    private List<Cliente> clientes = new ArrayList<>();

    // Agregar
    public void agregar(Cliente c) {
        clientes.add(c);
    }

    // Recorrer: quien la usa hace el for sobre esta lista
    public List<Cliente> getClientes() {
        return clientes;
    }

    // Buscar: devuelve el primer cliente con ese RUT, o null si no hay ninguno
    public Cliente buscarPorRut(String rut) {
        for (Cliente c : clientes) {
            if (c.getRut().equals(rut)) {
                return c;
            }
        }
        return null;
    }

    // Filtrar: devuelve todos los clientes cuyo correo contiene el dominio indicado.
    // Se revisa que no haya null antes de usar contains, para evitar errores.
    public List<Cliente> filtrarPorDominio(String dominio) {
        List<Cliente> resultado = new ArrayList<>();
        for (Cliente c : clientes) {
            if (c.getCorreo() != null && dominio != null && c.getCorreo().contains(dominio)) {
                resultado.add(c);
            }
        }
        return resultado;
    }
}
