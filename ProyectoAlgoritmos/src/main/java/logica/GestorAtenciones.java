package logica;

import modelo.Atencion;
import modelo.Cliente;
import java.util.ArrayList;
import java.util.List;

public class GestorAtenciones {
    private List<Atencion> listaAtenciones;

    public GestorAtenciones() {
        listaAtenciones = new ArrayList<>();
    }

    // ===== AGREGAR UNA NUEVA ATENCIÓN =====
    public void agregarAtencion(Atencion atencion) {
        listaAtenciones.add(atencion);
    }

    // ===== LISTAR TODAS LAS ATENCIONES =====
    public List<Atencion> listarAtenciones() {
        return listaAtenciones;
    }

    // ===== BUSCAR ATENCIONES POR NOMBRE DE CLIENTE =====
    public List<Atencion> buscarPorCliente(String nombreCliente) {
        List<Atencion> resultado = new ArrayList<>();
        for (Atencion a : listaAtenciones) {
            // ✅ Compara correctamente el nombre del cliente
            if (a.getCliente() != null &&
                    a.getCliente().getNombre().equalsIgnoreCase(nombreCliente)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    // ===== ELIMINAR ATENCIÓN POR ID =====
    public void eliminarAtencionPorId(int id) {
        listaAtenciones.removeIf(a -> a.getId() == id);
    }

    // ===== ACTUALIZAR ESTADO DE UNA ATENCIÓN =====
    public void actualizarEstado(int id, String nuevoEstado) {
        for (Atencion a : listaAtenciones) {
            if (a.getId() == id) {
                a.setEstado(nuevoEstado);
                break;
            }
        }
    }

    // ===== OBTENER CANTIDAD TOTAL DE ATENCIONES =====
    public int contarAtenciones() {
        return listaAtenciones.size();
    }
}
