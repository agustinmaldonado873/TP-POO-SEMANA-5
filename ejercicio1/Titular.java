package ejercicio1;

public class Titular {
    private String nombre;
    private String dni;
    // Asociación bidireccional con Pasaporte
    private Pasaporte pasaporte;

    public Titular(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    void setPasaporte(Pasaporte pasaporte) { // se llama desde Pasaporte
        this.pasaporte = pasaporte;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public Pasaporte getPasaporte() { return pasaporte; } // <- faltaba

    @Override
    public String toString() {
        return "Titular{" + "nombre='" + nombre + "', dni='" + dni + "'}";
    }
}
