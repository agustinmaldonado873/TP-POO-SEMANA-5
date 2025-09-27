package ejercicio11;

// Dependencia de uso: no guarda la canción, solo la recibe en el método
public class Reproductor {
    public void reproducir(Cancion c) {
        if (c == null) {
            System.out.println("No hay canción para reproducir.");
        } else {
            System.out.println("Reproduciendo: " + c.getTitulo() +
                    " - " + c.getArtista().getNombre() +
                    " (" + c.getDuracionSeg() + "s)");
        }
    }
}

