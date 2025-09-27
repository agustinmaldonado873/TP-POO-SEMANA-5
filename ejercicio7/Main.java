package ejercicio7;

public class Main {
    public static void main(String[] args) {
        Motor m = new Motor("Nafta", "MTR-009988");
        Conductor c = new Conductor("Sofía Rivas", "B1234567");

        Vehiculo v = new Vehiculo("AB123CD", "Toyota Corolla 2020", m, c);

        System.out.println(v);
        System.out.println("¿Conductor ↔ Vehiculo OK? " + (c.getVehiculo() == v));
    }
}
