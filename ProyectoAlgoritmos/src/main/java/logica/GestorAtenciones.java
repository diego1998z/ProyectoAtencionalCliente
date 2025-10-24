package logica;
import modelo.Atencion;

public class GestorAtenciones {
    private NodoLE inicio;
    private NodoLE fin;

    public void insertar(Atencion dato) {
        NodoLE nuevo = new NodoLE(dato);
        if (inicio == null) {
            inicio = fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
    }

    public void mostrar() {
        NodoLE aux = inicio;
        while (aux != null) {
            System.out.println(aux.getDato());
            aux = aux.getSiguiente();
        }
    }

    public void buscarPorCliente(String nombre) {
        NodoLE aux = inicio;
        while (aux != null) {
            if (aux.getDato().getCliente().equalsIgnoreCase(nombre)) {
                System.out.println("Encontrado: " + aux.getDato());
            }
            aux = aux.getSiguiente();
        }
    }
}
