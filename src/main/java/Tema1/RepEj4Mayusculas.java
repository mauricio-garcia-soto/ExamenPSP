package Tema1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;

public class RepEj4Mayusculas {
    public static void main(String args[]) throws FileNotFoundException {
        try(FileReader fr= new FileReader("frases.txt");
            BufferedReader br= new BufferedReader(fr);
            FileOutputStream ou=new FileOutputStream("frases_matusculas.txt");) {
            String linea;
            while ((linea= br.readLine()) !=null){
                String mayus=linea.toUpperCase()+"\n";
                ou.write( mayus.getBytes());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}
