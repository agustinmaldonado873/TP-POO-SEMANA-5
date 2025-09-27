package ejercicio8;

public class Main {
    public static void main(String[] args) {
        Usuario u = new Usuario("Carla Díaz", "carla@example.com");

        Documento d = new Documento(
                "Contrato de servicios",
                "Contenido del contrato...",
                "ABC123DEF456",     // codigoHash
                "2025-09-27",       // fecha
                u                   // usuario firmante (agregación en FirmaDigital)
        );

        System.out.println(d);
    }
}

