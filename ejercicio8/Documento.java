package ejercicio8;

// Composición: Documento crea su FirmaDigital internamente
public class Documento {
    private String titulo;
    private String contenido;
    private FirmaDigital firma; // composición

    public Documento(String titulo, String contenido,
                     String codigoHash, String fecha, Usuario usuarioFirmante) {
        this.titulo = titulo;
        this.contenido = contenido;
        // composición: la firma se crea dentro del Documento
        this.firma = new FirmaDigital(codigoHash, fecha, usuarioFirmante);
    }

    @Override
    public String toString() {
        return "Documento{titulo='" + titulo + "', contenido='" + contenido +
               "', firma=" + firma + "}";
    }
}

