package ejercicio2;

public class Main {
    public static void main(String[] args) {
        Bateria bat = new Bateria("BL-45", 5000);
        Usuario usr = new Usuario("María López", "40111222");

        Celular cel = new Celular(
                "356789012345678",
                "Samsung",
                "S25",
                bat,   // agregación: le paso una batería existente
                usr    // asociación bidireccional
        );

        System.out.println(cel);
        System.out.println("¿Usuario ↔ Celular OK? " + (usr.getCelular() == cel));
    }
}
