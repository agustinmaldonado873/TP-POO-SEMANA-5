package ejercicio3;

// Asociación unidireccional: Libro -> Autor (guarda referencia)
// Agregación: Libro -> Editorial (recibe una instancia existente)

public class Libro {
    private String titulo;
    private String isbn;
    private Autor autor;        // asociación unidireccional
    private Editorial editorial; // agregación

    public Libro(String titulo, String isbn, Autor autor, Editorial editorial) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.editorial = editorial; // agregación: no “posee” fuertemente, solo referencia
    }

    public String getTitulo() { return titulo; }
    public String getIsbn() { return isbn; }
    public Autor getAutor() { return autor; }
    public Editorial getEditorial() { return editorial; }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", isbn='" + isbn + '\'' +
                ", autor=" + autor +
                ", editorial=" + editorial +
                '}';
    }
}
