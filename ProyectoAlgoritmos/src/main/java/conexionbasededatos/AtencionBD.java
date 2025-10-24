package conexionbasededatos;

import modelo.Atencion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtencionBD {

    public static boolean registrarAtencion(Atencion atencion) {
        String sql = "INSERT INTO atenciones (cliente, tecnico, tipo, descripcion, fecha) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBaseDeDatos.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, atencion.getCliente());
            ps.setString(2, atencion.getTecnico());
            ps.setString(3, atencion.getTipo());
            ps.setString(4, atencion.getDescripcion());
            ps.setString(5, atencion.getFecha());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al registrar: " + e.getMessage());
            return false;
        }
    }

    public static List<Atencion> listarAtenciones() {
        List<Atencion> lista = new ArrayList<>();
        String sql = "SELECT * FROM atenciones";
        try (Connection con = ConexionBaseDeDatos.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Atencion a = new Atencion(
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("tecnico"),
                        rs.getString("tipo"),
                        rs.getString("descripcion"),
                        rs.getString("fecha"));
                lista.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
}
