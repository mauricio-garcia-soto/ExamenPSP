package Tema1;

import java.io.IOException;
import java.util.Scanner;

public class ComandosProcess {
    public static void main(String args[]){
        ProcessBuilder builder=new ProcessBuilder("ls","-la");
        try {
            Process process=builder.start();
            Scanner lector= new Scanner(process.getInputStream());
            while (lector.hasNext()){
                System.out.println(lector.nextLine());
            }
            try {
                int exitCode=process.waitFor();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
