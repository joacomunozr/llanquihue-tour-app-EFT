package data;

import java.util.ArrayList;
import java.util.List;
import model.ColaboradorExterno;
import model.Guia;
import model.Registrable;
import model.Vehiculo;

/**
 * Guarda guías, vehículos y colaboradores en una sola lista de tipo Registrable
 * (polimorfismo) y arma el texto para mostrarlos.
 */
public class GestorEntidades {
    private List<Registrable> entidades = new ArrayList<>();

    public void agregar(Registrable entidad) {
        entidades.add(entidad);
    }

    public List<Registrable> getEntidades() {
        return entidades;
    }

    /**
     * Arma el resumen de cada entidad y su detalle propio en UN solo recorrido.
     * Se usa StringBuilder porque modifica el mismo texto, en vez de crear un String nuevo
     * en cada vuelta del for. instanceof pregunta de qué tipo es cada objeto, y la variable
     * (g, v, c) ya queda lista para usar sin hacer casting.
     */
    public String listarTodo() {
        StringBuilder texto = new StringBuilder();
        for (Registrable e : entidades) {
            texto.append(e.mostrarDatos());
            if (e instanceof Guia g) {
                texto.append(" -> opera con ").append(g.getOperador().getNombre());
            } else if (e instanceof Vehiculo v) {
                texto.append(v.getCapacidad() >= 15 ? " -> grupos grandes" : " -> grupos pequeños");
            } else if (e instanceof ColaboradorExterno c) {
                texto.append(" -> opera con ").append(c.getOperador().getNombre());
            }
            texto.append("\n");
        }
        return texto.toString();
    }
}
