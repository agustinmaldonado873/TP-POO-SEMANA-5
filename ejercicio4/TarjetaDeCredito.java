package ejercicio4;

// Asociación bidireccional con Cliente
// Agregación con Banco

public class TarjetaDeCredito {
    private String numero;
    private String fechaVencimiento;

    private Cliente cliente; // bidireccional
    private Banco banco;     // agregación

    public TarjetaDeCredito(String numero, String fechaVencimiento, Cliente cliente, Banco banco) {
        this.numero = numero;
        this.fechaVencimiento = fechaVencimiento;
        this.cliente = cliente;
        this.banco = banco;

        if (cliente != null) {
            cliente.setTarjeta(this); // mantener bidireccionalidad
        }
    }

    public String getNumero() { return numero; }
    public String getFechaVencimiento() { return fechaVencimiento; }
    public Cliente getCliente() { return cliente; }
    public Banco getBanco() { return banco; }

    @Override
    public String toString() {
        return "TarjetaDeCredito{" +
                "numero='" + numero + '\'' +
                ", fechaVencimiento='" + fechaVencimiento + '\'' +
                ", cliente=" + cliente +
                ", banco=" + banco +
                '}';
    }
}
