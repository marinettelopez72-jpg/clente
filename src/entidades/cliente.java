package entidades;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class cliente {

    public String enviar(String IP, int puerto, String usuario, String accion) {

        try {

            Socket socket = new Socket(IP, puerto);

            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true
            );

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            String datos = usuario + "," + accion;

            salida.println(datos);

            String respuesta = entrada.readLine();

            socket.close();

            return respuesta;

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}