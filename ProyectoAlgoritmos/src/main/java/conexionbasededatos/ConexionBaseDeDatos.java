package conexionbasededatos;
import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBaseDeDatos {
    private static final String URL = "jdbc:mysql://localhost:3306/tayka";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static Connection conectar() {
        try {
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println(" Conexión exitosa a MySQL");
            return conexion;
        } catch (Exception e) {
            System.out.println(" Error de conexión: " + e.getMessage());
            return null;
        }
    }
}
