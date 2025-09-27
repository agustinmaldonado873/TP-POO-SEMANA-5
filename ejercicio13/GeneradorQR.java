package ejercicio13;

// Dependencia de creacion: crea CodigoQR dentro del metodo y no lo guarda
public class GeneradorQR {
    public void generar(String valor, Usuario usuario) {
        CodigoQR qr = new CodigoQR(valor, usuario); // se crea aca
        System.out.println("QR generado: " + qr);
        // se usa y no se guarda como atributo -> dependencia de creacion
    }
}
