//Fecha de entrega: 13 de diciembre de 2026
//Hecho por: Marypaz Elizondo Corrales
//Descripción: Es una aplicación cliente-servidor para el gimnasio
//con sockets y concurrencia, conectada a Apache Derby para iniciar sesión o
//registrar usuarios, ver ejercicios con sus instrucciones y descripciones, crear
//rutinas personalizadas y guardar o exportar rutinas para consultarlas.
package avance.pkg2marypazelizondocorrales;

import GUI.IniciarSesion;

public class Main {

    public static void main(String[] args) {
        //Inicia el servidor en un hilo aparte para no bloquear la ventana
        Thread hiloServidor = new Thread(() -> ServidorGym.main(args));
        hiloServidor.setDaemon(true);
        hiloServidor.start();

        //Abre la interfaz gráfica del cliente
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new IniciarSesion().setVisible(true);
            }
        });
    }
}