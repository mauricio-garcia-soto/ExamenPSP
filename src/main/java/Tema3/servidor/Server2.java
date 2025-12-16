package Tema3.servidor;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;

public class Server2 {
    public static void main(String args[]){
            try {
                DatagramSocket serverSocket= new DatagramSocket(40000);
                byte[]informacion= new byte[1024];
                DatagramPacket paqueteRecibido= new DatagramPacket(informacion, informacion.length);
                while (true){
                    byte[] buffer = new byte[1024];
                    DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);
                    serverSocket.receive(paquete);

                    String mensaje = new String(paquete.getData(), 0, paquete.getLength());
                    String[] partes = mensaje.split(",");

                    ArrayList<Integer> numeros = new ArrayList<>();
                    for (String p : partes) {
                        numeros.add(Integer.parseInt(p.trim()));
                    }
                    int mayor = numeroMayor(numeros);
                    int menor = numeroMenor(numeros);
                    float media = media(numeros);

                    String respuesta = "MAX=" + mayor + " MIN=" + menor + " MEDIA=" + media;
                    byte[] enviar = respuesta.getBytes();

                    DatagramPacket respuestaPaquete =
                            new DatagramPacket(enviar, enviar.length,
                                    paquete.getAddress(), paquete.getPort());

                    serverSocket.send(respuestaPaquete);
                }



            } catch (SocketException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
    }
    public static int numeroMayor(ArrayList<Integer> listaNumeros){
        for (int i=0;i<listaNumeros.size();i++){
            int aux;
            if (i+1>=listaNumeros.size()){
                if (listaNumeros.get(i+1)>listaNumeros.get(i)){
                        aux=listaNumeros.get(i);
                        listaNumeros.set(i,listaNumeros.get(i+1));
                        listaNumeros.set(i+1,aux);
                }
            }

        }
        return listaNumeros.get(0);
    }
    public static int numeroMenor(ArrayList<Integer> listaNumeros){
        for (int i=0;i<listaNumeros.size();i++){
            int aux;
            if (i+1>=listaNumeros.size()){
                if (listaNumeros.get(i+1)>listaNumeros.get(i)){
                    aux=listaNumeros.get(i);
                    listaNumeros.set(i,listaNumeros.get(i+1));
                    listaNumeros.set(i+1,aux);
                }
            }

        }
        return listaNumeros.get(listaNumeros.size());
    }
  public static Float media(ArrayList<Integer>listaNumeros){
      int total = 0;
        for (int i=0;i<listaNumeros.size();i++){
            total+=listaNumeros.get(i);
        }
        float media=total/listaNumeros.size();
        return media;
  }

}
