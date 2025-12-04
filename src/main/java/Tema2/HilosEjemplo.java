package Tema2;

public class HilosEjemplo implements Runnable{

    @Override
    public void run() {
        for(int i=0;i<5;i++){
            try {
                System.out.println(Thread.currentThread().getName()+ "contador " +i);
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
