public class Pedido {
    Cliente cliente;
    Producto producto;
    int cajas;
    boolean despachado;

    Pedido(Cliente cliente, Producto producto, int cajas) {
        this.cliente = cliente;
        this.producto = producto;
        this.cajas = cajas;
        this.despachado = false;
    }

    double pesoDelPedido() {
        return cajas * producto.peso;
    }

    void procesar(Camion camion) {
        System.out.println("======== PROCESANDO PEDIDO ========");
        System.out.println("Cliente:   " + cliente.nombre + " (" + cliente.ciudad + ")");
        System.out.println("Producto:  " + producto.nombre);
        System.out.println("Cajas:     " + cajas);
        System.out.println("Peso total: " + pesoDelPedido() + " kg");
        System.out.println("Camion:    " + camion.placa);
        System.out.println();

        if (despachado) {
            System.out.println("Este pedido ya fue despachado.");
        } else if (!producto.hayStock(cajas)) {
            System.out.println("No se puede procesar: stock insuficiente.");
        } else if (!camion.cabe(pesoDelPedido())) {
            System.out.println("No se puede procesar: el camion no tiene espacio.");
            System.out.println("Necesita: " + pesoDelPedido() + " kg | Libre: " + camion.espacioLibre() + " kg.");
        } else {
            producto.despachar(cajas);
            camion.cargar(pesoDelPedido());
            despachado = true;
            System.out.println("Pedido DESPACHADO a " + cliente.nombre + "!");
        }
        System.out.println("===================================");
        System.out.println();
    }
}
