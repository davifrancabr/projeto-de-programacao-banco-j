public class ContaPoupanca extends Conta {

    private static final double TAXA = 0.05;

    public ContaPoupanca(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void calcularRendimento(){
        double rendimento = saldo * TAXA;
        saldo += rendimento;
        registrarHistorico("Rendimento de 5% aplicado: +R$ " + String.format("%.2f", rendimento));
        System.out.println("  ✓ Rendimento de 5% aplicado: +R$ " + String.format("%.2f", rendimento));
        System.out.println(" Novo saldo: R$ " + String.format("%.2f", saldo));
    }

    @Override
    public String getTipo() {
        return "Conta Poupança";
    }
}
