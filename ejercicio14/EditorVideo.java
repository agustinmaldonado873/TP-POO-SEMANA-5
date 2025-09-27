package ejercicio14;

// Dependencia de creacion: crea Render dentro del metodo y no lo guarda
public class EditorVideo {
    public void exportar(String formato, Proyecto proyecto) {
        Render r = new Render(formato, proyecto); // se crea aca
        System.out.println("Export listo: " + r);
        // No se almacena como atributo -> dependencia de creacion
    }
}
