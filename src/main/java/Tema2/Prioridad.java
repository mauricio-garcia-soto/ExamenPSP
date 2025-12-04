package Tema2;

public class Prioridad {
        public static void main(String args []){
            Thread hiloMaxP= new Thread(new tic(),"hiloTic");
            Thread hilominP= new Thread(new tac(),"hiloTac");
            hilominP.setPriority(1);
            hiloMaxP.setPriority(10);
            hilominP.start();
            hiloMaxP.start();


        }

    }

    class tic implements Runnable{
        @Override
        public void run(){
            while (true){
                System.out.println("tic");
            }

        }
    }
    class tac implements Runnable{
        @Override
        public void run(){
            while (true){
                System.out.println("tac");
            }

        }
    }
