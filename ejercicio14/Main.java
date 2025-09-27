package ejercicio14;

public class Main {
    public static void main(String[] args) {
        Proyecto p = new Proyecto("Spot publicitario", 2);
        EditorVideo editor = new EditorVideo();
        editor.exportar("MP4 1080p", p);
    }
}
