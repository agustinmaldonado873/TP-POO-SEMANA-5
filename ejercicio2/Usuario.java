package ejercicio2;

public class Usuario {
    private String nombre;
    private String dni;
    // Asociación bidireccional 1↔1
    private Celular celular;

    public Usuario(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    void setCelular(Celular celular) { // lo setea Celular para mantener la bidireccionalidad
        this.celular = celular;
    }

    public String getNombre() { return nombre; }
    public String getDni() { return dni; }
    public Celular getCelular() { return celular; }

    @Override
    public String toString() {
        return "Usuario{" + "nombre='" + nombre + "', dni='" + dni + "'}";
    }
}
