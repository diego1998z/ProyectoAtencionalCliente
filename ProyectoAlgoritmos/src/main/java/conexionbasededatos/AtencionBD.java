package conexionbasededatos;


import modelo.Atencion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtencionBD {

    // Insertar nueva atención
    public static void registrarAtencion(Atencion a) {
        String sql = "INSERT INTO atenciones (cliente, tecnico, tipo, descripcion, fecha) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBaseDeDatos.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getCliente());
            ps.setString(2, a.getTecnico());
            ps.setString(3, a.getTipo());
            ps.setString(4, a.getDescripcion());
            ps.setString(5, a.getFecha());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al registrar atención: " + e.getMessage());
        }
    }

    // Listar todas las atenciones
    public static List<Atencion> listarAtenciones() {
        List<Atencion> lista = new ArrayList<>();
        String sql = "SELECT * FROM atenciones";
        try (Connection con = ConexionBaseDeDatos.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Atencion(
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("tecnico"),
                        rs.getString("tipo"),
                        rs.getString("descripcion"),
                        rs.getString("fecha")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar atenciones: " + e.getMessage());
        }
        return lista;
    }

    // Eliminar por ID
    public static void eliminarAtencion(int id) {
        String sql = "DELETE FROM atenciones WHERE id = ?";
        try (Connection con = ConexionBaseDeDatos.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar atención: " + e.getMessage());
        }
    }
    public static void actualizarEstado(int id, String nuevoEstado) {
        String sql = "UPDATE atenciones SET estado = ? WHERE id = ?";
        try (Connection con = ConexionBaseDeDatos.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al actualizar estado: " + e.getMessage());
        }
    }
    public List<Atencion> listarPorTecnico(String tecnicoNombre) {
        List<Atencion> lista = new ArrayList<>();
        String sql = "SELECT * FROM tayka.atenciones WHERE tecnico = ?";
        try (Connection con = ConexionBaseDeDatos.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tecnicoNombre);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(new Atencion(
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("tecnico"),
                        rs.getString("tipo"),
                        rs.getString("descripcion"),
                        rs.getString("fecha"),
                        rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }



}
