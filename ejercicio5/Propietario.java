package ejercicio5;

public class Propietario {
    private String nombre;
    private String dni;
    private Computadora computadora; // bidireccional

    public Propietario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    void setComputadora(Computadora computadora) {
        this.computadora = computadora;
    }

    public Computadora getComputadora() { return computadora; }

    @Override
    public String toString() {
        return "Propietario{nombre='" + nombre + "', dni='" + dni + "'}";
    }
}
