package ejercicio10;

// Composicion con ClaveSeguridad (se crea adentro)
// Asociacion bidireccional con Titular

public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad clave; // composicion
    private Titular titular;      // bidireccional

    public CuentaBancaria(String cbu, double saldo,
                          String codigoClave, String fechaUltCambio,
                          Titular titular) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.clave = new ClaveSeguridad(codigoClave, fechaUltCambio); // composicion
        this.titular = titular;
        if (titular != null) titular.setCuenta(this);
    }

    @Override
    public String toString() {
        return "CuentaBancaria{cbu='" + cbu + "', saldo=" + saldo +
               ", clave=" + clave + ", titular=" + titular + "}";
    }
}

