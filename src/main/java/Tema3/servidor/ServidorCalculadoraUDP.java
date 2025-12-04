package Tema3.servidor;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ServidorCalculadoraUDP {
    public static void main(String args[]) {
        try {
            DatagramSocket socket = new DatagramSocket(9876);
            byte[] reciveData = new byte[1024];

            while (true) {
                DatagramPacket recibePaquetes = new DatagramPacket(reciveData, reciveData.length);
                socket.receive(recibePaquetes);
                String respuestaServer;
                String mensaje = new String(recibePaquetes.getData(), 0, recibePaquetes.getLength());
                String[] respuesta = mensaje.split(":");
                String operacion = respuesta[0];
                int a = Integer.parseInt(respuesta[1]);
                int b = Integer.parseInt(respuesta[2]);
                if (operacion.equalsIgnoreCase("suma")) {

                    respuestaServer="el resultado de la suma es " + suma(a, b);
                } else if (operacion.equalsIgnoreCase("resta")) {
                    respuestaServer="el resultado de la resta es " + resta(a, b);
                } else {
                    respuestaServer="saliendo del programa";

                }
                byte[]sendData= respuestaServer.getBytes();
                InetAddress clientIp=recibePaquetes.getAddress();
                int clientPort=recibePaquetes.getPort();
                DatagramPacket enviarPaquete= new DatagramPacket(sendData, sendData.length,clientIp,clientPort);
                socket.send(enviarPaquete);
             }



         } catch (Exception e) {
             throw new RuntimeException(e);
         }
    }
    public static int suma(int a,int b){
        return a+b;
    }
    public static int resta(int a,int b){
        return a-b;
    }

}
