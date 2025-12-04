package Tema3.servidor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class HiloCalculadora implements Runnable{
    private Socket socket;
    private BufferedReader in;
    private PrintWriter ou;
    public HiloCalculadora(Socket socket){
        this.socket=socket;
        try {
            in=new BufferedReader(new InputStreamReader(socket.getInputStream()) );
            ou= new PrintWriter (socket.getOutputStream(),true);


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void run() {

        try {
            String mensage=in.readLine();
            String[] partes= mensage.split("#");
            int resp=Integer.parseInt(partes[0]);
            int a=Integer.parseInt(partes[1]);
            int b=Integer.parseInt(partes[2]);
            switch (resp){
                case 1:
                    ou.println( suma(a,b));
                    break;
                case 2:
                    ou.println( resta(a,b));
                    break;
                case 3:
                    ou.println(multiplicar(a,b));
                    break;
                case 4:
                    ou.println(dividir(a,b));
                    break;

            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


public static int suma(int a,int b){
    return a+b;
}
public static int resta(int a,int b){
    return a-b;
}
public static float multiplicar(int a,int b){
    return a*b;
}
public static float dividir(int a,int b){
    return a/b;
}
}
