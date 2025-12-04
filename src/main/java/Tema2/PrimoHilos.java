package Tema2;

public class PrimoHilos implements Runnable {
    int inicio;
    int parar;

    public PrimoHilos(int inicio, int parar) {
        this.inicio = inicio;
        this.parar=parar;
    }

    @Override
    public void run() {
        for (int i=inicio;i<=parar;i++){
            if (esPrimo(i)){
                System.out.println(i+" es primo");
            }else{
                System.out.println(i+" no es primo");
            }
        }
    }
    public static boolean esPrimo(int numero){
// Los números menores o iguales a 1 no son primos
        if (numero <= 1) {
            return false;
        }
// Comprobamos si es divisible por algún número desde 2 hasta 'numero - 1'
        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false; // Si es divisible, no es primo
            }
        }
        return true; // Si no es divisible por ningún número, es primo
    }

    public int getInicio() {
        return inicio;
    }

    public void setInicio(int inicio) {
        this.inicio = inicio;
    }

    public int getParar() {
        return parar;
    }

    public void setParar(int parar) {
        this.parar = parar;
    }
}
