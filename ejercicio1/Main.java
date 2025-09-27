package ejercicio1;

public class Main {
    public static void main(String[] args) {
        // Crear un titular
        Titular t = new Titular("Pepe Gomez", "40545665");

        // Crear un pasaporte asociado al titular y con una foto
        Pasaporte p = new Pasaporte(
                "AR-1234567",
                "2025-09-26",
                "pepe-gomez.jpg",
                "JPEG",
                t
        );

        // Mostrar resultados
        System.out.println(p);
        System.out.println("¿Titular ↔ Pasaporte OK? " + (t.getPasaporte() == p));
    }
}
