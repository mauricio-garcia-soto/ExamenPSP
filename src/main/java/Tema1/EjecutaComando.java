package Tema1;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Scanner;

public class EjecutaComando {
    private String comando;
    private ArrayList<String> opciones;

    public EjecutaComando(String comando, ArrayList<String> opciones) {
        this.comando = comando;
        this.opciones = opciones;
    }

    public void ejecutar() {
        ArrayList<String> comandoEntero = new ArrayList<>();
        comandoEntero.add(comando);
        comandoEntero.addAll(opciones);

        ProcessBuilder pb = new ProcessBuilder(comandoEntero);
        pb.redirectErrorStream(true);

        try {
            Process proceso = pb.start();
            Scanner lector = new Scanner(new InputStreamReader(proceso.getInputStream()));
            while (lector.hasNextLine()) {
                System.out.println(lector.nextLine());
            }
            int exitCode = proceso.waitFor();
            if (exitCode != 0) {
                System.err.println("El comando se ha ejecutado con algún error. Código de salida: " + exitCode);
            } else {
                System.out.println("Comando ejecutado correctamente.");
            }
        } catch (Exception e) {
            System.err.println("Error al ejecutar el comando: " + e.getMessage());
        }
    }
}
