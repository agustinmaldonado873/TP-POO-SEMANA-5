package ejercicio1;

// Composición: Pasaporte crea su propia Foto
// Asociación bidireccional: mantiene referencia a Titular y sincroniza el lado inverso

public class Pasaporte {
    private String numero;
    private String fechaEmision;
    private Foto foto;       // composición (1 a 1, vida ligada al pasaporte)
    private Titular titular; // asociación bidireccional

    public Pasaporte(String numero, String fechaEmision,
                     String imagenFoto, String formatoFoto,
                     Titular titular) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new Foto(imagenFoto, formatoFoto); // composición: se crea adentro
        this.titular = titular;

        // Mantener bidireccionalidad:
        if (titular != null) {
            titular.setPasaporte(this);
        }
    }

    public String getNumero() { return numero; }
    public String getFechaEmision() { return fechaEmision; }
    public Foto getFoto() { return foto; }
    public Titular getTitular() { return titular; }

    @Override
    public String toString() {
        return "Pasaporte{" +
                "numero='" + numero + '\'' +
                ", fechaEmision='" + fechaEmision + '\'' +
                ", foto=" + foto +
                ", titular=" + titular +
                '}';
    }
}
