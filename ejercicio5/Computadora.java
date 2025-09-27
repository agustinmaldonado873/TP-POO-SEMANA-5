package ejercicio5;

// Composición con PlacaMadre (se crea adentro)
// Asociación bidireccional con Propietario

public class Computadora {
    private String marca;
    private String numeroSerie;
    private PlacaMadre placa;     // composición
    private Propietario propietario; // bidireccional

    public Computadora(String marca, String numeroSerie,
                       String modeloPlaca, String chipsetPlaca,
                       Propietario propietario) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placa = new PlacaMadre(modeloPlaca, chipsetPlaca); // composición
        this.propietario = propietario;
        if (propietario != null) propietario.setComputadora(this);
    }

    @Override
    public String toString() {
        return "Computadora{marca='" + marca + "', numeroSerie='" + numeroSerie +
               "', placa=" + placa + ", propietario=" + propietario + "}";
    }
}
