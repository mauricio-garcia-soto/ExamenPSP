package Tema3.cliente;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente3 {
    public static final int puerto=60000;
   public static Socket socket;
    public static void main(String args[]) throws IOException {
        try {
            socket= new Socket("localhost",puerto);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out= new PrintWriter(socket.getOutputStream(),true);
            Scanner teclado= new Scanner(System.in);
            System.out.println("introduce una frase");
            String frase= teclado.nextLine();
            out.println(frase);
            String respuesta= in.readLine();
            System.out.println(respuesta);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
