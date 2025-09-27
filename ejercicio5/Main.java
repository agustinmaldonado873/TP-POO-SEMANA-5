package ejercicio5;

public class Main {
    public static void main(String[] args) {
        Propietario prop = new Propietario("Luis Pérez", "40123456");

        Computadora pc = new Computadora(
                "Lenovo", "SN-ABC123",
                "B550", "AMD B550",
                prop
        );

        System.out.println(pc);
        System.out.println("¿Propietario ↔ Computadora OK? " + (prop.getComputadora() == pc));
    }
}
