package Tema3.servidor;

import java.io.*;
import java.net.Socket;

public class HiloCronometro implements Runnable {

    private Socket socket;

    public HiloCronometro(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true
            );

            int segundos = Integer.parseInt(in.readLine());

            int h = segundos / 3600;
            int m = (segundos % 3600) / 60;
            int s = segundos % 60;

            String resultado = String.format("%02d:%02d:%02d", h, m, s);
            out.println(resultado);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
