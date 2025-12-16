package Tema3.servidor;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Server1 {
    public static void main(String args[]){

        try {
            DatagramSocket socket= new DatagramSocket(12345);
            byte[] reciveData= new byte[1024];
            while (true){
            DatagramPacket recibirPaquete=new DatagramPacket(reciveData, reciveData.length);
            socket.receive(recibirPaquete);
            String respuesta;
            String mensaje= new String(recibirPaquete.getData(),0,recibirPaquete.getLength());
            int cantidadPalabras=mensaje.split(" ").length;
                int cantidadLetras = mensaje.replace(" ", "").length();
            respuesta="el mensaje que has envidado es "+mensaje+" tiene "+cantidadPalabras+" palabras y "+cantidadLetras+" letras";
            byte[] sendData= respuesta.getBytes();
                InetAddress ipCliente = recibirPaquete.getAddress();
                int puertoCliente=recibirPaquete.getPort();
                DatagramPacket sendPacket= new DatagramPacket(sendData, sendData.length,ipCliente,puertoCliente);
                socket.send(sendPacket);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
