package controlador;
import logica.*;
import modelo.Atencion;
import conexionbasededatos.AtencionBD;
import java.util.List;

public class ControladorAtencion {
    private GestorAtenciones gestor = new GestorAtenciones();

    public void registrarAtencion(Atencion a) {
        gestor.insertar(a);
        AtencionBD.registrarAtencion(a);
    }

    public void mostrarLista() {
        gestor.mostrar();
    }

    public void buscarPorCliente(String cliente) {
        gestor.buscarPorCliente(cliente);
    }

    public List<Atencion> listarDesdeBD() {
        return AtencionBD.listarAtenciones();
    }
}
