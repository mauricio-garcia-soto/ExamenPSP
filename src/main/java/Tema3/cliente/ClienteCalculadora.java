package Tema3.cliente;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteCalculadora {
    public static final int puerto = 12345;
    public static Socket socket;

    public static void main(String args[]) throws IOException {
        try {
            socket = new Socket("localhost", puerto);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner sc = new Scanner(System.in);
            System.out.println("introduce 1- para sumar 2- para restar 3- para multiplicar 4-para dividir");
            int respuesta = sc.nextInt();
            sc.nextLine();
            System.out.println("introduce el valor de a");
            int a = sc.nextInt();
            sc.nextLine();
            System.out.println("introduce el valor de b");
            int b = sc.nextInt();
            sc.nextLine();
            String resp=respuesta+"#"+a+"#"+b;
            out.println(resp);
            String resultado= in.readLine();
            System.out.println(resultado);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}