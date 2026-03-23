public class ContaCorrente extends Conta  implements Tributavel {

    private static final double TAXA = 20.0;
    private static final double ALIQUOTA_TRIBUTO = 0.005;
    
    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void calcularRendimento() {
        if (saldo < TAXA) {
            System.out.println("  ✗ Saldo insuficiente para cobrar a taxa de manutenção.");
            return;
        }

        saldo -= TAXA;
        registrarHistorico("Taxa de manutenção descontada: R$ " + String.format("%.2f", TAXA));
        System.out.println("  ✓ Taxa de manutenção de R$ " + String.format("%.2f", TAXA) + " descontada.");
        System.out.println(" Novo saldo: R$ " + String.format("%.2f", saldo));
    }

    @Override
    public String getTipo() {
        return "Conta Corrente";
    }


    @Override
    public double calcularTributo() {
        return saldo * ALIQUOTA_TRIBUTO;
    }
}
