import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    private static int contadorNumero = 10000;


    protected int numeroConta;
    protected String titular;
    protected double saldo;
    protected List<String> historico;

    public Conta(String titular, double saldoInicial) {
        this.numeroConta = ++contadorNumero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.historico = new ArrayList<>();

        registrarHistorico("Conta criada com saldo inicial de R$ " + String.format("%.2f", saldoInicial));
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("  ✗ Valor do depósito deve ser positivo.");
            return;
        }
        saldo += valor;
        registrarHistorico("Depósito de R$ " + String.format("%.2f", valor));
        System.out.println("  ✓ Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.println("  ✗ O valor do saque deve ser positivo.");
            return false;
        }

        if (valor > saldo) {
            System.out.println("  ✗ Saldo insuficiente. Saldo atual: R$ " + String.format("%.2f", saldo));
            return false;
        }

        saldo -= valor;
        registrarHistorico("Saque de R$ " + String.format("%.2f", valor));
        System.out.println("  ✓ Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
        return true;
    }

    public boolean transferir(Conta destino, double valor) {
        if (destino == null) {
            System.out.println("  ✗ Conta de destino não encontrado.");
            return false;
        }
        if (this.numeroConta == destino.numeroConta) {
            System.out.println("  ✗ Não é possível transferir para mesma conta.");
            return false;
        }


        if (!this.sacar(valor)) return false;

        destino.creditar(valor);
        destino.registrarHistorico("Transferência recebida de R$ " + String.format("%.2f", valor)
                + " da conta " + this.numeroConta + " (" + this.titular + ")");
        registrarHistorico("Transferência de R$ " + String.format("%.2f", valor)
                + " para conta " + destino.numeroConta + " (" + destino.titular + ")");
        return true;
    }

    public abstract void calcularRendimento();

    public abstract String getTipo();

    public void exibirDados() {
        System.out.println("Número da conta : " + numeroConta);
        System.out.println("Titular         : " + titular);
        System.out.println("Tipo            : " + getTipo());
        System.out.println("Saldo           : " + String.format("R$ %.2f", saldo));
    }

    public void exibirHistorico() {
        System.out.println("\n === Histórico de operações - Conta " + numeroConta +  " (" + titular + ") ===");
        if (historico.isEmpty()) {
            System.out.println(" Nenhuma operação registrada.");
            return;
        }

        for (int i = 0; i < historico.size(); i++) {
            System.out.printf("  %2d. %s%n", i + 1, historico.get(i));
        }
    }

    protected void registrarHistorico(String descricao) {
        historico.add(descricao);
    }




    public int getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    private void creditar(double valor){
        saldo += valor;
    }
}
