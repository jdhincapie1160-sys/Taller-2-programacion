public class Producto {
    String nombre;
    double peso;
    int stock;

    Producto(String nombre, double peso, int stock) {
        this.nombre = nombre;
        this.peso = peso;
        this.stock = stock;
    }

    boolean hayStock(int cajas) {
        if (cajas <= 0) {
            return false;
        }
        return cajas <= stock;
    }

    void despachar(int cajas) {
        if (hayStock(cajas)) {
            stock = stock - cajas;
            System.out.println("Despachadas " + cajas + " cajas de " + nombre + ".");
            System.out.println("Stock restante: " + stock);
        } else {
            System.out.println("No hay suficiente stock de " + nombre + ".");
            System.out.println("Stock disponible: " + stock);
        }
    }

    void mostrarInfo() {
        System.out.println("Producto: " + nombre + " | Peso: " + peso + " kg/caja | Stock: " + stock);
    }
}
