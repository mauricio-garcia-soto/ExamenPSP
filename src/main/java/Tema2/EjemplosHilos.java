package Tema2;

public class EjemplosHilos {
    public static void main(String args[]){

          Thread [] hilos = new Thread[8];
          for (int i = 0; i < 8; i++) {
              hilos[i]= new Thread(new HilosEjemplo(),"hilo"+(i+1));
              hilos[i].start();
          }


        for (int i=1;i<=5;i++){
            System.out.println("main contador "+i);
            try {
                Thread.sleep(1000);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }

        for (int i=0; i< hilos.length;i++){
            try {
                hilos[i].join();
            } catch (Exception e) {
                System.err.println("no se han cargado los hilos");
            }
        }

}
    }

