package controlador;

import conexionbasededatos.AtencionBD;
import modelo.Atencion;
import java.util.ArrayList;
import java.util.List;

public class ControladorAtencion {

    private List<Atencion> listaAtenciones; // lista temporal (RAM)

    public ControladorAtencion() {
        listaAtenciones = new ArrayList<>();
    }

    // ====== REGISTRAR ======
    public void registrarAtencion(Atencion atencion) {
        listaAtenciones.add(atencion);                // agrega a la lista temporal
        AtencionBD.registrarAtencion(atencion);       // guarda en BD
    }

    // ====== LISTAR DESDE BD ======
    public List<Atencion> listarDesdeBD() {
        listaAtenciones = AtencionBD.listarAtenciones();
        return listaAtenciones;
    }

    // ====== ELIMINAR ======
    public void eliminarAtencion(int id) {
        // Elimina de la lista
        listaAtenciones.removeIf(a -> a.getId() == id);
        // Elimina de la base de datos
        AtencionBD.eliminarAtencion(id);
    }

    // ====== ORDENAR POR CLIENTE ======
    public void ordenarPorCliente() {
        // simple burbuja o lambda
        listaAtenciones.sort((a1, a2) -> a1.getCliente().compareToIgnoreCase(a2.getCliente()));
    }
    public void actualizarEstadoAtencion(int id, String nuevoEstado) {
        AtencionBD.actualizarEstado(id, nuevoEstado);
    }
    public List<Atencion> listarAtenciones() {
        AtencionBD atencionBD = new AtencionBD();
        return atencionBD.listarAtenciones();
    }
    public List<Atencion> listarPorTecnico(String tecnicoNombre) {
        AtencionBD bd = new AtencionBD();
        return bd.listarPorTecnico(tecnicoNombre);
    }

}
