package Tema1;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Scanner;

public class RepEj2Ejecuta {
   private String comando;
   private ArrayList<String>opciones;
    public RepEj2Ejecuta(String comando,ArrayList<String> opciones){
        this.comando=comando;
        this.opciones=opciones;
    }
    public void ejecutar(){
        ArrayList<String>comandoEntero=new ArrayList<>();
        comandoEntero.add(comando);
        comandoEntero.addAll(opciones);

        ProcessBuilder pb=new ProcessBuilder(comandoEntero);
        pb.redirectErrorStream(true);
    try {
        Process proceso= pb.start();
        Scanner lector= new Scanner(new InputStreamReader(proceso.getInputStream()));
        while (lector.hasNextLine()){
            System.out.println(lector.nextLine());
        }
        int exitCode=proceso.waitFor();
        if (exitCode!=0){
            System.err.println("ha habido un error");
        }else {
            System.out.println("comando ejecutado correctamente");
        }
    } catch (IOException | InterruptedException e) {
        throw new RuntimeException(e);
    }
    }
}
