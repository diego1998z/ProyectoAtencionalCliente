package conexionbasededatos;

import modelo.Atencion;
import modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtencionBD {
    private Connection con;

    public AtencionBD() {
        con = ConexionBaseDeDatos.conectar();
    }

    // ===== REGISTRAR ATENCIÓN =====
    public void registrarAtencion(Atencion a) {
        String sql = "INSERT INTO atenciones (cliente, tecnico, tipo, descripcion, fecha, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            // ✅ Usa el nombre del cliente, no el objeto completo
            ps.setString(1, a.getCliente().getNombre());
            ps.setString(2, a.getTecnico());
            ps.setString(3, a.getTipo());
            ps.setString(4, a.getDescripcion());
            ps.setString(5, a.getFecha());
            ps.setString(6, a.getEstado());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Error al registrar atención: " + e.getMessage());
        }
    }

    // ===== LISTAR TODAS LAS ATENCIONES =====
    public List<Atencion> listarAtenciones() {
        List<Atencion> lista = new ArrayList<>();
        String sql = "SELECT * FROM atenciones";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                // ✅ Reconstruir el objeto Cliente
                Cliente c = new Cliente(0, rs.getString("cliente"), "", "", "");
                Atencion a = new Atencion(
                        rs.getInt("id"),
                        c,
                        rs.getString("tecnico"),
                        rs.getString("tipo"),
                        rs.getString("descripcion"),
                        rs.getString("fecha"),
                        rs.getString("estado")
                );
                lista.add(a);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al listar atenciones: " + e.getMessage());
        }

        return lista;
    }

    // ===== ELIMINAR ATENCIÓN =====
    public void eliminarAtencion(int id) {
        String sql = "DELETE FROM atenciones WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar atención: " + e.getMessage());
        }
    }

    // ===== ACTUALIZAR ESTADO =====
    public void actualizarEstadoAtencion(int id, String nuevoEstado) {
        String sql = "UPDATE atenciones SET estado = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar estado: " + e.getMessage());
        }
    }

    // ===== LISTAR ATENCIONES POR TÉCNICO =====
    public List<Atencion> listarPorTecnico(String tecnicoNombre) {
        List<Atencion> lista = new ArrayList<>();
        String sql = "SELECT * FROM atenciones WHERE tecnico = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, tecnicoNombre);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cliente c = new Cliente(0, rs.getString("cliente"), "", "", "");
                Atencion a = new Atencion(
                        rs.getInt("id"),
                        c,
                        rs.getString("tecnico"),
                        rs.getString("tipo"),
                        rs.getString("descripcion"),
                        rs.getString("fecha"),
                        rs.getString("estado")
                );
                lista.add(a);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al listar atenciones por técnico: " + e.getMessage());
        }

        return lista;
    }
}
