public class TestBanco {
    public static void main(String[] args) {

        CuentaAhorro ana = new CuentaAhorro("AH001", "Ana Perez", 50000, "2024-01-15");
        CuentaCorriente luis = new CuentaCorriente("CC001", "Luis Gomez", 20000);
        CuentaEmpresarial tech = new CuentaEmpresarial(
                "EM001", "Tech Solutions", 200000,
                "Tech Solutions", "123456789-0"
        );
        CuentaAhorro maria = new CuentaAhorro("AH002", "Maria Lopez", 15000, "2024-02-01");

        System.out.println("=== INFORMACIÓN INICIAL ===");
        ana.mostrarInfo();
        luis.mostrarInfo();
        tech.mostrarInfo();
        maria.mostrarInfo();

        System.out.println("\n=== OPERACIONES ===");
        ana.depositar(10000);
        luis.retirar(25000);
        tech.retirar(10000);
        maria.retirar(20000);

        System.out.println("\n=== APLICANDO INTERESES ===");
        ana.aplicarInteres();
        luis.aplicarInteres();
        tech.aplicarInteres();
        maria.aplicarInteres();

        System.out.println("\n=== ESTADO FINAL ===");
        ana.mostrarInfo();
        luis.mostrarInfo();
        tech.mostrarInfo();
        maria.mostrarInfo();

        double total = ana.getSaldo() + luis.getSaldo() + tech.getSaldo() + maria.getSaldo();
        double promedio = total / 4;

        System.out.println("\n=== RESUMEN ===");
        System.out.println("Total cuentas: 4");
        System.out.println("Saldo total: $" + total);
        System.out.println("Promedio saldo: $" + promedio);
    }
}