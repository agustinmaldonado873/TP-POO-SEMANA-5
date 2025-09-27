package ejercicio12;

// Asociacion unidireccional: Impuesto -> Contribuyente
public class Impuesto {
    private String tipo;            // p.ej. "Ganancias", "IVA"
    private double baseImponible;   // monto base
    private Contribuyente contribuyente;

    public Impuesto(String tipo, double baseImponible, Contribuyente contribuyente) {
        this.tipo = tipo;
        this.baseImponible = baseImponible;
        this.contribuyente = contribuyente;
    }

    public String getTipo() { return tipo; }
    public double getBaseImponible() { return baseImponible; }
    public Contribuyente getContribuyente() { return contribuyente; }

    @Override
    public String toString() {
        return "Impuesto{tipo='" + tipo + "', baseImponible=" + baseImponible +
               ", contribuyente=" + contribuyente + "}";
    }
}
