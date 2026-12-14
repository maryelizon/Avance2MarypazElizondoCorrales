//Gestiona la conexión JDBC hacia la base de datos Apache Derby
//usando la URL, usuario y contraseña configurados.
package avance.pkg2marypazelizondocorrales;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:derby://localhost:1527/sistema gym";
    private static final String USUARIO = "mary";
    private static final String CONTRASENA = "123";

    public static Connection getConexion() {
        try {
            Connection conn = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            return conn;
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
            return null;
        }
    }
}
