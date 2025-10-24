package logica;
import java.util.*;

public class GrafoRelaciones {
    // Mapa: técnico → lista de clientes atendidos
    private Map<String, Set<String>> relaciones = new HashMap<>();

    // Agrega una relación entre técnico y cliente
    public void agregarRelacion(String tecnico, String cliente) {
        relaciones.putIfAbsent(tecnico, new HashSet<>());
        relaciones.get(tecnico).add(cliente);
    }

    // Muestra todas las relaciones técnico-cliente
    public void mostrarRelaciones() {
        System.out.println("🔗 Relaciones técnico-cliente:");
        for (String tecnico : relaciones.keySet()) {
            System.out.println("Técnico: " + tecnico + " → Clientes: " + relaciones.get(tecnico));
        }
    }

    // Devuelve los clientes de un técnico
    public Set<String> obtenerClientes(String tecnico) {
        return relaciones.getOrDefault(tecnico, new HashSet<>());
    }

    // Devuelve todos los técnicos que atendieron a un cliente específico
    public Set<String> obtenerTecnicosDeCliente(String cliente) {
        Set<String> tecnicos = new HashSet<>();
        for (String tecnico : relaciones.keySet()) {
            if (relaciones.get(tecnico).contains(cliente)) {
                tecnicos.add(tecnico);
            }
        }
        return tecnicos;
    }
}
