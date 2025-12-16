package Tema1;

import java.io.*;
import java.util.Scanner;

public class RepEj4Padre {
    public static void main(String args[]){
        try{
            ProcessBuilder pb= new ProcessBuilder("java","Tema1.RepEj4Hijo");
            Process hijo= pb.start();
            PrintWriter pw= new PrintWriter(hijo.getOutputStream(),true);
            BufferedReader bf= new BufferedReader(new InputStreamReader(hijo.getInputStream()));

            Scanner teclado= new Scanner(System.in);
            System.out.println("escribe lo que quieras pasar a mayusculas");
            String frase= teclado.nextLine();
            pw.println(frase);
            pw.flush();
            while (true) {
                String respuesta= bf.readLine();
                if (respuesta!=null){
                    System.out.println(respuesta);
            }
               int resultado= hijo.waitFor();
                if (resultado!=0){
                    System.err.println("ha habiudo un error");
                }else {
                    System.out.println("todo correcto");
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
