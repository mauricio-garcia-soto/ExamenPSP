package Tema3.servidor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Hilo4 implements Runnable{
    Socket socket;
    BufferedReader in;
    PrintWriter out;
    public Hilo4(Socket socket){
        this.socket=socket;
        try {
            in= new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out=new PrintWriter(socket.getOutputStream());


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void run() {
        try {
            String mensaje=in.readLine();
           String respueta= devolerSinRepes(mensaje);
           out.println(respueta);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public static String devolerSinRepes(String mensaje){
        char[] letras=mensaje.toCharArray();
        char[]letrasNoRepes = new char[letras.length];
        String hola;
        boolean encontrado=true;
        for (int i=0;i<letras.length;i++){
            for (int j=0;j>i;j++){
                if (letras[i]==letrasNoRepes[j]){
                    encontrado=false;
                }
                if (encontrado){
                    letrasNoRepes[j]= letras[i];
                }
            }


        }
        return  String.valueOf(letrasNoRepes);
    }
}
