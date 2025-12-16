package Tema3.servidor;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server3 {
    public static final int port = 60000;
    public static ServerSocket serverSocket;
    public static void main(String args[]) throws IOException {
        serverSocket= new ServerSocket(port);
        Socket clientSocket;
        try {
            while (true){
                clientSocket=serverSocket.accept();
                Thread hilo= new Thread(new Hilo3(clientSocket));
                hilo.start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
