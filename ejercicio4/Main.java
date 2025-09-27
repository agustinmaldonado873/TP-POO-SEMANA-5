package ejercicio4;

public class Main {
    public static void main(String[] args) {
        Cliente c = new Cliente("Ana Torres", "40222444");
        Banco b = new Banco("Banco Nación", "30-99999999-7");

        TarjetaDeCredito t = new TarjetaDeCredito(
                "1234-5678-9012-3456",
                "12/2030",
                c,
                b
        );

        System.out.println(t);
        System.out.println("¿Cliente ↔ Tarjeta OK? " + (c.getTarjeta() == t));
    }
}
