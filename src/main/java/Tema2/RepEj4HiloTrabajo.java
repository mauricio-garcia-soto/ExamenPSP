package Tema2;

public class RepEj4HiloTrabajo extends Thread{
    int threadId;
    int n;
    int m;

    public RepEj4HiloTrabajo(int threadId,int n,int m){
        this.threadId=threadId;
        this.n=n;
        this.m=m;
    }
    @Override
    public void run(){
        for (int i = threadId;i<n;i+=m){
            System.out.println("hilo" +threadId+"indice"+i);
        }
    }


}
