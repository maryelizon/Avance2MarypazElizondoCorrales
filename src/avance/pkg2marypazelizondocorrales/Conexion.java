
package avance.pkg2marypazelizondocorrales;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:derby://localhost:1527/sistema%20gym";
    private static final String USUARIO = "mary";
    private static final String CONTRASENA = "123";

    public static Connection getConexion() {
        try {
            Connection conn = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            System.out.println("Conexión exitosa a Apache Derby.");
            return conn;
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
            return null;
        }
    }
}
