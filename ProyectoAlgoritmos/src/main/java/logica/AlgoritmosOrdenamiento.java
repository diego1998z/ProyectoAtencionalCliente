package logica;
import modelo.Atencion;
import java.util.List;

public class AlgoritmosOrdenamiento {

    public static void ordenarPorCliente(List<Atencion> lista) {
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                if (lista.get(j).getCliente().compareTo(lista.get(j + 1).getCliente()) > 0) {
                    Atencion temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
    }

    public static Atencion buscarPorId(List<Atencion> lista, int id) {
        for (Atencion a : lista) {
            if (a.getId() == id)
                return a;
        }
        return null;
    }
}
