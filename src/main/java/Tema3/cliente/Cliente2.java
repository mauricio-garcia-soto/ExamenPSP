package Tema3.cliente;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Cliente2 {
    public static void main( String args[]){
        Scanner teclado= new Scanner (System.in);
        try {
            int puerto= 40000;
            InetAddress ip= InetAddress.getByName("localhost");
            DatagramSocket socket= new DatagramSocket();
            System.out.println("introduce una lista de numeros");
            String lista=teclado.nextLine();
            byte [] datos= lista.getBytes();
            DatagramPacket enviarPaquete= new DatagramPacket(datos, datos.length,ip,puerto);
            socket.send(enviarPaquete);

            byte[]recibir= new byte[1024];
            DatagramPacket recibirPaquete=new DatagramPacket(recibir, recibir.length);
            socket.receive(recibirPaquete);
            String respuesta= new String(recibirPaquete.getData(),0,recibirPaquete.getLength());
            System.out.println(respuesta);

        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
