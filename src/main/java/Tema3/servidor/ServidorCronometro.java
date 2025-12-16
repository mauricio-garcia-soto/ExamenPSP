package Tema3.servidor;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
public class ServidorCronometro {
    static final int port = 12345;

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Servidor esperando cliente...");

            while (true) {
                Socket cliente = serverSocket.accept();
                Thread hilo = new Thread(new HiloCronometro(cliente));
                hilo.start();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}


