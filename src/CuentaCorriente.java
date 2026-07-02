public class CuentaCorriente extends CuentaBancaria {
    private double limiteSobregiro;
    private double porcentajeComisionSobregiro;

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial) {
        super(numeroCuenta, titular, saldoInicial, 0.0);
        this.limiteSobregiro = 50000;
        this.porcentajeComisionSobregiro = 5.0;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= saldo + limiteSobregiro) {
            saldo -= monto;

            if (saldo < 0) {
                double sobregiro = Math.abs(saldo);
                double comision = sobregiro * (porcentajeComisionSobregiro / 100);
                saldo -= comision;

                System.out.println("Comisión sobregiro: $" + comision);
            }

            System.out.println("Retiro exitoso. Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Límite excedido.");
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Límite sobregiro: $" + limiteSobregiro);
    }
}