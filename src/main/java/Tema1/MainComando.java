package Tema1;

import java.util.ArrayList;
import java.util.Scanner;

public class MainComando {
    public static void main(String args[]){
        ArrayList<String> opciones = new ArrayList<>();
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el comando que quieras ejecutar:");
        String comando = teclado.nextLine();
        EjecutaComando e1 = new EjecutaComando(comando, opciones);
        e1.ejecutar();
    }
}
