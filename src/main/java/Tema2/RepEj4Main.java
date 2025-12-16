package Tema2;

import java.util.Scanner;

public class RepEj4Main {
    public static void main(String args[]){
        Scanner tecaldo= new Scanner(System.in);
        System.out.println("introduce cuantoi trabajo hay ");
        int n= tecaldo.nextInt();
        tecaldo.nextLine();
        System.out.println("introduce copn cuantos hilos quieres trabajar");
        int m= tecaldo.nextInt();
        tecaldo.nextLine();
        Thread []hilos= new Thread[m];
        for (int i=0;i<m;i++){
            hilos[i]=new RepEj4HiloTrabajo(i,n,m);
            hilos[i].start();
        }

        for (int i=0;i<m;i++){
            try {
                hilos[i].join();


            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
