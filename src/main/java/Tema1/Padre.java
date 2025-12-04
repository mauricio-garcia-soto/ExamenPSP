package Tema1;

import java.io.*;
import java.util.Scanner;

public class Padre {
    public static void main(String args[]){
        try {
            ProcessBuilder pb= new ProcessBuilder("java" , "Hijo");

            Process hijo=pb.start();
            PrintWriter pw= new PrintWriter(new BufferedWriter(new OutputStreamWriter(hijo.getOutputStream())),true);
            BufferedReader br= new BufferedReader(new InputStreamReader(hijo.getInputStream()));



            Scanner teclado= new Scanner(System.in);
            System.out.println("introduce lo que quieras convertir a mayusculas escribe fin para salir");
            while (true){
                String linea= teclado.nextLine();
                pw.println(linea);
                if (linea.equalsIgnoreCase("fin")){
                    break;
                }
                String respuesta=br.readLine();
                if (respuesta!=null){
                    System.out.println("respuesta " +respuesta);
                }
            }

            hijo.waitFor();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}
