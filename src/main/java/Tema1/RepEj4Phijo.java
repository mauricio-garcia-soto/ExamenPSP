package Tema1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RepEj4Phijo {
    public static void main(String args[]){
        try {
            BufferedReader in= new BufferedReader(new InputStreamReader(System.in));
            String mensaje= in.readLine();

            System.out.println("enviar mensaje  "+mensaje );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
