public class CuentaEmpresarial extends CuentaBancaria {
    private String nombreEmpresa;
    private String RUT;
    private double comisionRetiro = 2000;

    public CuentaEmpresarial(String numeroCuenta, String titular, double saldoInicial,
                             String nombreEmpresa, String RUT) {
        super(numeroCuenta, titular, saldoInicial, 1.5);

        if (saldoInicial < 100000) {
            throw new IllegalArgumentException("Saldo mínimo para cuenta empresarial: $100,000");
        }

        this.nombreEmpresa = nombreEmpresa;
        this.RUT = RUT;
    }

    @Override
    public void retirar(double monto) {
        if ((monto + comisionRetiro) <= saldo) {
            saldo -= monto;
            saldo -= comisionRetiro;

            System.out.println("Retiro exitoso.");
            System.out.println("Comisión por retiro: $" + comisionRetiro);
            System.out.println("Nuevo saldo: $" + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Empresa: " + nombreEmpresa);
        System.out.println("RUT: " + RUT);
    }
}