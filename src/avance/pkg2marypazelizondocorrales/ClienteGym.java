//Cliente de red que se conecta por socket al servidor en el
//puerto 5000 para enviar peticiones y recibir respuestas de la aplicación.
package avance.pkg2marypazelizondocorrales;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClienteGym {

    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    private static String enviar(String mensaje) {
        try (
                Socket socket = new Socket(HOST, PUERTO);
                PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()))
        ) {
            salida.println(mensaje);
            String respuesta = entrada.readLine();
            return respuesta != null ? respuesta : "SIN_RESPUESTA";
        } catch (Exception e) {
            return "ERROR_CONEXION";
        }
    }

    public static boolean login(String usuario, String contrasena) {
        return "OK".equals(enviar("LOGIN|" + usuario + "|" + contrasena));
    }

    public static String registrar(String usuario, String contrasena) {
        return enviar("REGISTRO|" + usuario + "|" + contrasena);
    }

    public static boolean guardarRutina(String nombreRutina, String ejerciciosTexto) {
        return "GUARDADA".equals(enviar("GUARDAR_RUTINA|" + nombreRutina + "|" + ejerciciosTexto));
    }
}
