package Tema2;

public class RepEj5Tienda {
   public int stock;
    public RepEj5Tienda(int stock){
        this.stock=stock;
    }
    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    public synchronized void  comprarProducto(int cantidad){
        if (cantidad>stock){
            System.err.println("no se puede hacer esta compra");
        }else {
            System.out.println("compra realziada ocn exito");
        }
    }



}
