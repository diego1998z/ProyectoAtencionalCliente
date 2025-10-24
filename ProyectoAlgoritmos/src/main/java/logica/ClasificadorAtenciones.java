package logica;

import modelo.Atencion;

public class ClasificadorAtenciones {
    private NodoArbol raiz;

    // Clase interna: nodo del árbol
    private class NodoArbol {
        String tipo;
        Atencion dato;
        NodoArbol izq, der;

        public NodoArbol(String tipo, Atencion dato) {
            this.tipo = tipo;
            this.dato = dato;
            this.izq = this.der = null;
        }
    }

    // Inserta una atención en el árbol según su tipo
    public void insertar(Atencion atencion) {
        raiz = insertarRec(raiz, atencion.getTipo(), atencion);
    }

    private NodoArbol insertarRec(NodoArbol nodo, String tipo, Atencion atencion) {
        if (nodo == null) {
            return new NodoArbol(tipo, atencion);
        }
        // Orden alfabético de tipos (Hardware, Red, Software, etc.)
        if (tipo.compareToIgnoreCase(nodo.tipo) < 0) {
            nodo.izq = insertarRec(nodo.izq, tipo, atencion);
        } else if (tipo.compareToIgnoreCase(nodo.tipo) > 0) {
            nodo.der = insertarRec(nodo.der, tipo, atencion);
        }
        return nodo;
    }

    // Muestra el árbol InOrder (recorrido ordenado)
    public void mostrarClasificacion() {
        System.out.println("📊 Clasificación de atenciones por tipo:");
        mostrarRec(raiz);
    }

    private void mostrarRec(NodoArbol nodo) {
        if (nodo != null) {
            mostrarRec(nodo.izq);
            System.out.println("- Tipo: " + nodo.tipo + " → " + nodo.dato);
            mostrarRec(nodo.der);
        }
    }

    // Búsqueda por tipo
    public void buscarPorTipo(String tipo) {
        System.out.println("🔎 Buscando atenciones del tipo: " + tipo);
        buscarRec(raiz, tipo);
    }

    private void buscarRec(NodoArbol nodo, String tipo) {
        if (nodo == null) return;
        if (nodo.tipo.equalsIgnoreCase(tipo)) {
            System.out.println("Encontrado: " + nodo.dato);
        }
        buscarRec(nodo.izq, tipo);
        buscarRec(nodo.der, tipo);
    }
}
