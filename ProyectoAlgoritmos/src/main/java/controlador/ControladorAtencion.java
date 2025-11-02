package controlador;

import conexionbasededatos.AtencionBD;
import modelo.Atencion;
import java.util.ArrayList;
import java.util.List;

public class ControladorAtencion {

    private List<Atencion> listaAtenciones; // lista temporal (RAM)
    private AtencionBD atencionBD;          // objeto de conexión a BD

    public ControladorAtencion() {
        listaAtenciones = new ArrayList<>();
        atencionBD = new AtencionBD(); // ✅ instanciamos el acceso a la BD
    }

    // ====== REGISTRAR ======
    public void registrarAtencion(Atencion atencion) {
        listaAtenciones.add(atencion);
        atencionBD.registrarAtencion(atencion); // ✅ ahora se llama con el objeto
    }

    // ====== LISTAR DESDE BD ======
    public List<Atencion> listarDesdeBD() {
        listaAtenciones = atencionBD.listarAtenciones();
        return listaAtenciones;
    }

    // ====== ELIMINAR ======
    public void eliminarAtencion(int id) {
        listaAtenciones.removeIf(a -> a.getId() == id);
        atencionBD.eliminarAtencion(id);
    }

    // ====== ORDENAR POR CLIENTE ======
    public void ordenarPorCliente() {
        listaAtenciones.sort((a1, a2) -> {
            if (a1.getCliente() == null || a2.getCliente() == null) return 0;
            return a1.getCliente().getNombre().compareToIgnoreCase(a2.getCliente().getNombre());
        });
    }

    // ====== ACTUALIZAR ESTADO ======
    public void actualizarEstadoAtencion(int id, String nuevoEstado) {
        atencionBD.actualizarEstadoAtencion(id, nuevoEstado);
    }

    // ====== LISTAR TODAS ======
    public List<Atencion> listarAtenciones() {
        return atencionBD.listarAtenciones();
    }

    // ====== LISTAR POR TÉCNICO ======
    public List<Atencion> listarPorTecnico(String tecnicoNombre) {
        return atencionBD.listarPorTecnico(tecnicoNombre);
    }
}
