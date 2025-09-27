package ejercicio11;

public class Main {
    public static void main(String[] args) {
        // Crear artista
        Artista a = new Artista("Gustavo Cerati");

        // Crear canción con artista
        Cancion c = new Cancion("Crimen", 260, a);

        // Crear reproductor y reproducir canción
        Reproductor r = new Reproductor();
        r.reproducir(c);
    }
}

