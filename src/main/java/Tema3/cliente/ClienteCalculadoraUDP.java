        package Tema3.cliente;

        import java.net.DatagramPacket;
        import java.net.DatagramSocket;
        import java.net.InetAddress;
        import java.util.Scanner;

        public class ClienteCalculadoraUDP {
            public static void main(String args[]){
                Scanner teclado=new Scanner(System.in);
                try {
                    DatagramSocket datagramSocket=new DatagramSocket();
                    InetAddress address= InetAddress.getByName("localhost");
                    int serverPort= 9876;
                    System.out.println("introduce suma o resta o escribe salir para acabar");
                    String resp=teclado.nextLine();
                    System.out.println("introduce el valor de a");
                    int a =teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("introduce el valor de b");
                    int b =teclado.nextInt();
                    teclado.nextLine();
                    resp+=":"+Integer.toString(a)+":"+Integer.toString(b);
                    byte[] datos= resp.getBytes();


                    DatagramPacket enviarPaquete= new DatagramPacket(datos,datos.length,address,serverPort);
                    datagramSocket.send(enviarPaquete);

                    byte[]recibe=new byte[1024];
                    DatagramPacket recibirPaquete= new DatagramPacket(recibe,recibe.length);
                    datagramSocket.receive(recibirPaquete);
                    String mensaje=new String(recibirPaquete.getData(),0,recibirPaquete.getLength());
                    System.out.println("el resultado de la operacion es " +mensaje);


                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

        }
