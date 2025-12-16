package Tema3.cliente;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Cliente1 {
    public static void main(String args[]){
        Scanner teclado=new Scanner(System.in);
        try {
            DatagramSocket socket= new DatagramSocket();
            InetAddress ip=InetAddress.getByName("localHost");
            int port= 12345;
            System.out.println("introduce una frase");
            String frase= teclado.nextLine();
            byte[] datos=frase.getBytes();
            DatagramPacket enviarPaquete= new DatagramPacket(datos,datos.length,ip,port);

           socket.send(enviarPaquete);

           byte[]recibir= new byte[1024];
           DatagramPacket recibirPaquete= new DatagramPacket(recibir, recibir.length);
           socket.receive(recibirPaquete);
           String respuesta= new String(recibirPaquete.getData(),0,recibirPaquete.getLength());
            System.out.println(respuesta.toString());

        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
