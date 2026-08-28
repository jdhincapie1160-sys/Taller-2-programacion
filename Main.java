public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Juan", "Bogota");
        Cliente cliente2 = new Cliente("Maria", "Medellin");
        Cliente cliente3 = new Cliente("Pedro", "Cali");

        Producto producto1 = new Producto("Televisor", 15.0, 10);
        Producto producto2 = new Producto("Refrigerador", 80.0, 5);
        Producto producto3 = new Producto("Microondas", 12.0, 3);

        Camion camion = new Camion("TRUCK-01", 500);

        System.out.println();
        System.out.println("--- Estado inicial ---");
        producto1.mostrarInfo();
        producto2.mostrarInfo();
        producto3.mostrarInfo();
        System.out.println(camion.ficha());
        System.out.println();

        Pedido pedido1 = new Pedido(cliente1, producto1, 3);
        Pedido pedido2 = new Pedido(cliente2, producto2, 2);
        Pedido pedido3 = new Pedido(cliente3, producto3, 5);
        Pedido pedido4 = new Pedido(cliente1, producto1, 2);

        pedido1.procesar(camion);
        pedido2.procesar(camion);
        pedido3.procesar(camion);
        pedido4.procesar(camion);

        System.out.println("--- Estado final ---");
        producto1.mostrarInfo();
        producto2.mostrarInfo();
        producto3.mostrarInfo();
        System.out.println(camion.ficha());
    }
}
