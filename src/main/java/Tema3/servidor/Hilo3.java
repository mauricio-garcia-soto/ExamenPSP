package Tema3.servidor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Hilo3 implements Runnable {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public Hilo3(Socket socket) {
        this.socket = socket;
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        try {
            String mensaje = in.readLine();
            String invertida = voltear(mensaje);
            int letras = contarLetras(mensaje);

            out.println("PALABRA_INVERTIDA=" + invertida + " | LETRAS=" + letras);

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static String voltear(String mensaje) {
        return new StringBuilder(mensaje).reverse().toString();
    }

    public static int contarLetras(String mensaje) {
        return mensaje.replace(" ", "").length();
    }
}