package ejercicio13;

public class Main {
    public static void main(String[] args) {
        Usuario u = new Usuario("Laura Perez", "laura@example.com");
        GeneradorQR gen = new GeneradorQR();
        gen.generar("USR-123-XYZ", u);
    }
}

