package ejercicio11;

// Asociación unidireccional: Cancion -> Artista
public class Cancion {
    private String titulo;
    private int duracionSeg; // duración en segundos
    private Artista artista;

    public Cancion(String titulo, int duracionSeg, Artista artista) {
        this.titulo = titulo;
        this.duracionSeg = duracionSeg;
        this.artista = artista;
    }

    public String getTitulo() { return titulo; }
    public int getDuracionSeg() { return duracionSeg; }
    public Artista getArtista() { return artista; }

    @Override
    public String toString() {
        return "Cancion{titulo='" + titulo + "', duracionSeg=" + duracionSeg +
                ", artista=" + artista + "}";
    }
}
