package ejercicio7;

// Agregación con Motor (se inyecta un Motor existente)
// Asociación bidireccional con Conductor

public class Vehiculo {
    private String patente;
    private String modelo;
    private Motor motor;         // agregación
    private Conductor conductor; // bidireccional

    public Vehiculo(String patente, String modelo, Motor motor, Conductor conductor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor;
        this.conductor = conductor;
        if (conductor != null) conductor.setVehiculo(this);
    }

    @Override
    public String toString() {
        return "Vehiculo{patente='" + patente + "', modelo='" + modelo +
               "', motor=" + motor + ", conductor=" + conductor + "}";
    }
}
