package logica;
import java.util.LinkedList;
import java.util.Queue;
import modelo.Atencion;

public class ColaPendientes {
    private Queue<Atencion> cola = new LinkedList<>();

    public void agregar(Atencion a) {
        cola.offer(a);
    }

    public Atencion atender() {
        return cola.poll();
    }

    public void mostrar() {
        for (Atencion a : cola) {
            System.out.println(a);
        }
    }
}
