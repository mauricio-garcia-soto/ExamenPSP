package Tema3.cliente;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClienteCronometro {
    static final int port = 12345;

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", port);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true
            );

            Scanner teclado = new Scanner(System.in);
            System.out.println("Introduce segundos:");
            int segundos = teclado.nextInt();

            out.println(segundos);

            String respuesta = in.readLine();
            System.out.println("Tiempo: " + respuesta);

            socket.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}