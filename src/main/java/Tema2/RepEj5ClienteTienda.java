package Tema2;

public class RepEj5ClienteTienda implements Runnable {
RepEj5Tienda tienda= new RepEj5Tienda(10);
int catidad;

    public RepEj5ClienteTienda(RepEj5Tienda tienda, int catidad) {
        this.tienda = tienda;
        this.catidad = catidad;
    }

    @Override
    public void run() {
        tienda.comprarProducto(catidad);
    }
}
