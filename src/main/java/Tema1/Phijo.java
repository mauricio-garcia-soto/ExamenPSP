package Tema1;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Phijo {
    public static void main(String args[]){
        try {
            BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
            String mensaje;
           while ((mensaje= br.readLine()) !=null){
               if (mensaje.equalsIgnoreCase("fin")){
                   break;
               }
               System.out.println(mensaje.toUpperCase());
               System.out.flush();
           }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
