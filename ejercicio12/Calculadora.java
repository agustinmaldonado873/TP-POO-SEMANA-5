package ejercicio12;

// Dependencia de uso: usa Impuesto en un metodo, no lo guarda como atributo
public class Calculadora {

    // Regla simple de ejemplo: alicuotas distintas por tipo
    public double calcular(Impuesto imp) {
        double tasa;
        switch (imp.getTipo()) {
            case "IVA":        tasa = 0.21; break;
            case "Ganancias":  tasa = 0.30; break;
            default:           tasa = 0.10; // generico
        }
        return imp.getBaseImponible() * tasa;
    }

    public void imprimirResultado(Impuesto imp) {
        double monto = calcular(imp);
        System.out.println("Impuesto " + imp.getTipo() + " para "
                + imp.getContribuyente().getNombre()
                + ": $" + monto);
    }
}
