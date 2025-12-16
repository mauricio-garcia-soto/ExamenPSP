package Tema1;

import java.util.ArrayList;
import java.util.Scanner;

public class RepEj2Main {
    public static void main(String args[]){
        ArrayList<String>opciones=new ArrayList<>();
        Scanner teclado= new Scanner(System.in);
        System.out.println("introduce el comando que quieres ejecutar");
        String comando=teclado.nextLine();

        RepEj2Ejecuta ejecutor = new RepEj2Ejecuta(comando, opciones);
        ejecutor.ejecutar();

    }

}
