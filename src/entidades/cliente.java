package entidades;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class cliente {

    public String buscar(String ip, int puerto, int clave) {

        try {

            Socket socket = new Socket(ip, puerto);

            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true
            );

            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            salida.println("BUSCAR," + clave);

            StringBuilder sb = new StringBuilder();

            String linea;

            while ((linea = entrada.readLine()) != null) {
                sb.append(linea).append("\n");
            }

            socket.close();

            return sb.toString();

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}