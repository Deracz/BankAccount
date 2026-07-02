public class CuentaAhorro extends CuentaBancaria {
    private String fechaApertura;

    public CuentaAhorro(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {
        super(numeroCuenta, titular, saldoInicial, 2.5);

        if (saldoInicial < 10000) {
            throw new IllegalArgumentException("Saldo mínimo para cuenta ahorro: $10,000");
        }

        this.fechaApertura = fechaApertura;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Fecha apertura: " + fechaApertura);
    }
}
