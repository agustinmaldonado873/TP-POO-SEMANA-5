package ejercicio8;

// Agregación: la firma "usa" un Usuario existente
public class FirmaDigital {
    private String codigoHash;
    private String fecha;    // ISO o como string simple
    private Usuario usuario; // agregación

    public FirmaDigital(String codigoHash, String fecha, Usuario usuario) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "FirmaDigital{codigoHash='" + codigoHash + "', fecha='" + fecha +
               "', usuario=" + usuario + "}";
    }
}
