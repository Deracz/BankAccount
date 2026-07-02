public abstract class CuentaBancaria {
    private String numeroCuenta;
    private String titular;
    protected double saldo;
    private double tasaInteres;

    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial, double tasaInteres) {
        if (saldoInicial < 0 || tasaInteres < 0) {
            throw new IllegalArgumentException("Saldo o tasa inválida.");
        }

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.tasaInteres = tasaInteres;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso: $" + monto);
            System.out.println("Nuevo saldo: $" + saldo);
        }
    }

    public abstract void retirar(double monto);

    public void aplicarInteres() {
        double interes = saldo * (tasaInteres / 100);
        saldo += interes;
        System.out.println("Interés aplicado: $" + interes);
    }

    public void mostrarInfo() {
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: $" + saldo);
        System.out.println("Tasa de interés: " + tasaInteres + "%");
    }
}