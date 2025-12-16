package Tema3.cliente;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente4 {
    public static int port=61000;
   public static Socket socket;
    public static void main(String args[]){
        try {
            socket=new Socket("localhost",port);
            BufferedReader in= new BufferedReader(new InputStreamReader(socket.getInputStream()) );
            PrintWriter out= new PrintWriter(socket.getOutputStream());
            Scanner teclado= new Scanner(System.in);
            System.out.println("introduce la frase");
            String frase=teclado.nextLine();
            out.println(frase);
            String respuesta=in.readLine();
            System.out.println(respuesta);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }
}
