//Gestiona la lógica de ejercicios y rutinas sin usar
//archivos .dat ni serialización local.
package avance.pkg2marypazelizondocorrales;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class GestorEjercicios {

    public boolean validarUsuario(String user, String pass) {
        String sql = "SELECT id FROM usuarios WHERE usuario = ? AND contrasena = ?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps == null) {
                return false;
            }
            ps.setString(1, user);
            ps.setString(2, pass);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
            return false;
        }
    }

    public boolean existeUsuario(String user) {
        String sql = "SELECT id FROM usuarios WHERE LOWER(usuario) = LOWER(?)";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps == null) {
                return false;
            }
            ps.setString(1, user);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            System.out.println("Error al verificar usuario: " + e.getMessage());
            return false;
        }
    }

    public String registrarUsuario(String user, String pass) {
        if (user == null || pass == null || user.trim().isEmpty() || pass.trim().isEmpty()) {
            return "DATOS_INVALIDOS";
        }
        if (existeUsuario(user.trim())) {
            return "EXISTE";
        }

        String sql = "INSERT INTO usuarios (usuario, contrasena) VALUES (?, ?)";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps == null) {
                return "ERROR_BD";
            }
            ps.setString(1, user.trim());
            ps.setString(2, pass.trim());
            int filas = ps.executeUpdate();
            return filas > 0 ? "REGISTRADO" : "ERROR";
        } catch (Exception e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
            return "ERROR";
        }
    }

    public boolean guardarRutina(String nombreRutina, String ejerciciosTexto) {
        String sql = "INSERT INTO rutinas (nombre_rutina, ejercicios_texto) VALUES (?, ?)";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            if (ps == null) {
                return false;
            }
            ps.setString(1, nombreRutina);
            ps.setString(2, ejerciciosTexto);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al guardar rutina: " + e.getMessage());
            return false;
        }
    }

    public List<Ejercicio> obtenerEjercicios() {
        List<Ejercicio> lista = new ArrayList<>();
        String sql = "SELECT nombre, tipo, descripcion, instrucciones FROM ejercicios";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null;
             ResultSet rs = ps != null ? ps.executeQuery() : null) {
            while (rs != null && rs.next()) {
                lista.add(new Ejercicio(
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getString("descripcion"),
                        rs.getString("instrucciones")
                ));
            }
        } catch (Exception e) {
            System.out.println("Error al consultar ejercicios: " + e.getMessage());
        }
        return lista;
    }
}
