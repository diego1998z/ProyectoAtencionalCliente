package logica;
import java.util.Stack;
import modelo.Atencion;

public class HistorialEliminaciones {
    private Stack<Atencion> pila = new Stack<>();

    public void push(Atencion a) {
        pila.push(a);
    }

    public Atencion deshacerEliminacion() {
        return pila.isEmpty() ? null : pila.pop();
    }
}
