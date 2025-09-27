package ejercicio2;

// Agregación: el Celular recibe una Bateria existente (no la "posee" fuertemente).
// Asociación bidireccional con Usuario (1 a 1).

public class Celular {
    private String imei;
    private String marca;
    private String modelo;

    private Bateria bateria;  // agregación
    private Usuario usuario;  // asociación bidireccional

    public Celular(String imei, String marca, String modelo, Bateria bateria, Usuario usuario) {
        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;  // agregación: se inyecta
        this.usuario = usuario;

        if (usuario != null) {
            usuario.setCelular(this); // mantener bidireccionalidad
        }
    }

    public String getImei() { return imei; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public Bateria getBateria() { return bateria; }
    public Usuario getUsuario() { return usuario; }

    @Override
    public String toString() {
        return "Celular{" +
                "imei='" + imei + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", bateria=" + bateria +
                ", usuario=" + usuario +
                '}';
    }
}

