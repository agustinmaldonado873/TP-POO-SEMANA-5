package ejercicio6;

public class Main {
    public static void main(String[] args) {
        Cliente c = new Cliente("Juan Pérez", "1122334455");
        Mesa m = new Mesa(5, 4);

        Reserva r = new Reserva("2025-09-28", "20:00", c, m);

        System.out.println(r);
        System.out.println("Cliente de la reserva: " + r.getCliente().getNombre());
        System.out.println("Mesa reservada: Nº " + r.getMesa().getNumero());
    }
}
