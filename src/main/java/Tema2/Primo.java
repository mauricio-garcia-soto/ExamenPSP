package Tema2;

public class Primo {
    public static void main(String args[]){
        Thread []hilos= new Thread[4];
        int limiteMin=1;
        int limiteMax=100000;
        for (int i=0;i<4;i++){
            hilos[i]=new Thread(new PrimoHilos(limiteMin,limiteMax),"thread"+i);
            hilos[i].start();
            limiteMin=limiteMax+1;
            limiteMax=limiteMax+100000;
        }
        for (int i=0; i<4;i++){
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(System.currentTimeMillis());
    }





}
