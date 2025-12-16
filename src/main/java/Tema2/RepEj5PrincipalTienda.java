package Tema2;

import java.util.ArrayList;

public class RepEj5PrincipalTienda {
    public static void main(String args[]){
            RepEj5Tienda tienda=new RepEj5Tienda(10);
            ArrayList<RepEj5ClienteTienda>clientes= new ArrayList<>();
            RepEj5ClienteTienda cliente1= new RepEj5ClienteTienda(tienda,5);
        RepEj5ClienteTienda cliente2= new RepEj5ClienteTienda(tienda,3);
        RepEj5ClienteTienda cliente3= new RepEj5ClienteTienda(tienda,8);
            clientes.add(cliente1);
            clientes.add(cliente2);
            clientes.add(cliente3);
            Thread[] hilos= new Thread[clientes.size()];
            for (int i=0;i<hilos.length;i++){
                hilos[i]=new Thread(clientes.get(i));
                hilos[i].start();
            }
            for (int i=0;i<hilos.length;i++){
                try {
                    hilos[i].join();

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
    }
}
