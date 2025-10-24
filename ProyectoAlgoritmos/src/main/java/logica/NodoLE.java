package logica;
import modelo.Atencion;

public class NodoLE {
    private Atencion dato;
    private NodoLE siguiente;

    public NodoLE(Atencion dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Atencion getDato() { return dato; }
    public NodoLE getSiguiente() { return siguiente; }
    public void setSiguiente(NodoLE siguiente) { this.siguiente = siguiente; }
}
