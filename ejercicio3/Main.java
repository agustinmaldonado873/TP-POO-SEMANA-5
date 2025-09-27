package ejercicio3;

public class Main {
    public static void main(String[] args) {
        Autor a = new Autor("Julio Cortázar", "Argentina");
        Editorial e = new Editorial("Sudamericana", "Av. Siempre Viva 742");

        Libro l = new Libro("Rayuela", "978-987-0000001", a, e);

        System.out.println(l);
        // Verificaciones simples
        System.out.println("Autor de libro: " + l.getAutor().getNombre());
        System.out.println("Editorial de libro: " + l.getEditorial().getNombre());
    }
}
