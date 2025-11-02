package logica;

import modelo.Atencion;
import java.util.List;

public class AlgoritmosOrdenamiento {

    // ===== ORDENAR POR NOMBRE DEL CLIENTE (Burbuja) =====
    public static void ordenarPorCliente(List<Atencion> lista) {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - i - 1; j++) {
                Atencion a1 = lista.get(j);
                Atencion a2 = lista.get(j + 1);

                // ✅ Compara los nombres de los clientes (String)
                if (a1.getCliente() != null && a2.getCliente() != null) {
                    if (a1.getCliente().getNombre()
                            .compareToIgnoreCase(a2.getCliente().getNombre()) > 0) {

                        // Intercambia posiciones
                        lista.set(j, a2);
                        lista.set(j + 1, a1);
                    }
                }
            }
        }
    }

    // ===== ORDENAR POR FECHA =====
    public static void ordenarPorFecha(List<Atencion> lista) {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - i - 1; j++) {
                Atencion a1 = lista.get(j);
                Atencion a2 = lista.get(j + 1);

                // ✅ Compara las fechas como String (YYYY-MM-DD)
                if (a1.getFecha().compareTo(a2.getFecha()) > 0) {
                    lista.set(j, a2);
                    lista.set(j + 1, a1);
                }
            }
        }
    }
}
