package ejercicio12;

public class Main {
    public static void main(String[] args) {
        Contribuyente c = new Contribuyente("Mario Diaz", "20-40111222-3");
        Impuesto imp = new Impuesto("Ganancias", 200000.0, c);

        Calculadora calc = new Calculadora();
        calc.imprimirResultado(imp); // dependencia de uso
    }
}
