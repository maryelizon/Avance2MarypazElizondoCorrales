//Servidor de red que escucha en el puerto 5000, acepta
//conexiones por sockets y atiende cada cliente en un hilo independiente.
package avance.pkg2marypazelizondocorrales;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorGym {

    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        System.out.println("Servidor Gym escuchando en el puerto " + PUERTO + "...");

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            while (true) {
                Socket clienteSocket = serverSocket.accept();
                System.out.println("Cliente conectado desde: " + clienteSocket.getInetAddress());

                Thread hilo = new Thread(() -> manejarCliente(clienteSocket));
                hilo.start();
            }
        } catch (IOException e) {
            System.out.println("Error en ServidorGym: " + e.getMessage());
        }
    }

    private static void manejarCliente(Socket socket) {
        GestorEjercicios gestor = new GestorEjercicios();

        try (
                Socket cliente = socket;
                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)
        ) {
            String peticion;
            while ((peticion = entrada.readLine()) != null) {
                String[] partes = peticion.split("\\|", -1);
                String accion = partes[0];

                switch (accion) {
                    case "LOGIN":
                        if (partes.length >= 3) {
                            salida.println(gestor.validarUsuario(partes[1], partes[2]) ? "OK" : "ERROR");
                        } else {
                            salida.println("ERROR");
                        }
                        break;

                    case "REGISTRO":
                        if (partes.length >= 3) {
                            salida.println(gestor.registrarUsuario(partes[1], partes[2]));
                        } else {
                            salida.println("ERROR");
                        }
                        break;

                    case "GUARDAR_RUTINA":
                        if (partes.length >= 3) {
                            salida.println(gestor.guardarRutina(partes[1], partes[2]) ? "GUARDADA" : "ERROR");
                        } else {
                            salida.println("ERROR");
                        }
                        break;

                    default:
                        salida.println("COMANDO_INVALIDO");
                        break;
                }
            }
        } catch (IOException e) {
            System.out.println("Conexión cerrada con cliente: " + e.getMessage());
        }
    }
}