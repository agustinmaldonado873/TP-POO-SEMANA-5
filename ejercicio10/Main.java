package ejercicio10;

public class Main {
    public static void main(String[] args) {
        Titular t = new Titular("Pedro Lopez", "40999888");

        CuentaBancaria cta = new CuentaBancaria(
                "0000003100001234567890",
                150000.0,
                "ABCD-1234",
                "2025-09-27",
                t
        );

        System.out.println(cta);
        System.out.println("Titular <-> Cuenta OK? " + (t.getCuenta() == cta));
    }
}
