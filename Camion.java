public class Camion {
    String placa;
    double capacidadKg;
    double cargaActualKg;
    boolean disponible;

    Camion(String placa, double capacidadKg) {
        this.placa = placa;
        this.capacidadKg = capacidadKg;
        this.cargaActualKg = 0;
        this.disponible = true;
        System.out.println("Camion " + placa + " listo (" + capacidadKg + " kg).");
    }

    double espacioLibre() {
        return capacidadKg - cargaActualKg;
    }

    boolean cabe(double kg) {
        if (kg <= 0) {
            return false;
        }
        return kg <= espacioLibre();
    }

    void cargar(double kg) {
        if (!disponible) {
            System.out.println("Error: Camion no disponible.");
        } else if (!cabe(kg)) {
            System.out.println("Error: No cabe " + kg + " kg. Libre: " + espacioLibre() + " kg.");
        } else {
            cargaActualKg = cargaActualKg + kg;
            System.out.println("Camion " + placa + ": cargados " + kg + " kg. Total: " + cargaActualKg + " kg.");
        }
    }

    void descargar(double kg) {
        if (kg > cargaActualKg) {
            System.out.println("Error: Solo hay " + cargaActualKg + " kg.");
        } else {
            cargaActualKg = cargaActualKg - kg;
            System.out.println("Camion " + placa + ": descargados " + kg + " kg. Total: " + cargaActualKg + " kg.");
        }
    }

    String ficha() {
        String estado = "Disponible";
        if (!disponible) {
            estado = "No disponible";
        }
        return "Camion " + placa + " | Cap: " + capacidadKg + " kg | Carga: " + cargaActualKg + " kg | " + estado;
    }
}
