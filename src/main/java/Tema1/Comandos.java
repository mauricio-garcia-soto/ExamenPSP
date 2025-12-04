package Tema1;

import java.util.Scanner;

public class Comandos {
    public static void main(String args[]){
        Runtime runtime=Runtime.getRuntime();
        try{
            Process process= runtime.exec("ls -la" );
            int resultado=process.waitFor();
            if (resultado==0){
                System.out.println("comando ejecutado");
            }else{
                System.out.println("ha habido un error");
            }
            Scanner entrada= new Scanner(process.getInputStream());
            while (entrada.hasNextLine()){
                System.out.println(entrada.nextLine());
            }

        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
