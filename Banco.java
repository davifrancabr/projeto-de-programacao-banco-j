import java.util.ArrayList;

public class Banco {

    private String nome;
    private ArrayList<Conta> contas;

    public Banco(String nome) {
        this.nome = nome;
        this.contas = new ArrayList<>();
    }

    public void cadastrarConta(Conta conta) {
        contas.add(conta);
    }

    public boolean removerConta(int numeroConta) {
        Conta conta = buscarConta(numeroConta);
        if (conta != null) {
            contas.remove(conta);
            return true;
        }
        return false;
    }

    public Conta buscarConta(int numeroConta) {
        for (Conta c : contas) {
            if (c.getNumeroConta() == numeroConta) {
                return c;
            }
        }
        return null;
    }

    public void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }

        System.out.println();
        System.out.println("  ┌──────────┬──────────────────────────┬──────────────────┬─────────────────────┐");
        System.out.println("  │  Número  │  Titular                 │  Tipo            │  Saldo              │");
        System.out.println("  ├──────────┼──────────────────────────┼──────────────────┼─────────────────────┤");
        for (Conta c : contas) {

            System.out.printf("  │  %-6d  │  %-24s│  %-16s│  R$ %-16s│%n",
                    c.getNumeroConta(),
                    truncar(c.getTitular(),22),
                    c.getTipo(),
                    String.format("%.2f", c.getSaldo()));
        }
        System.out.println("  └──────────┴──────────────────────────┴──────────────────┴─────────────────────┘");
    }

    public void depositar(int numeroConta, double valor) {
        Conta conta = buscarConta(numeroConta);
        if (conta == null) {
            System.out.println("  ✗ Conta não encontrada.");
            return;
        }
        conta.depositar(valor);
    }

    public void sacar(int numeroConta, double valor) {
        Conta conta = buscarConta(numeroConta);
        if (conta == null) {
            System.out.println("  ✗ Conta não encontrada.");
            return;
        }
        conta.sacar(valor);
    }

    public void transferir(int numeroOrigem, int numeroDestino, double valor) {
        Conta origem = buscarConta(numeroOrigem);
        Conta destino = buscarConta(numeroDestino);

        if (origem == null) {
            System.out.println("  ✗ Conta de origem não encontrada.");
            return;
        }

        if (destino == null) {
            System.out.println("  ✗ Conta de destino não encontrada.");
            return;
        }

        boolean ok = origem.transferir(destino, valor);
        if (ok) {
            System.out.println(" ✓ Transferência de R$ " + String.format("%.2f", valor)
                    + " realizada de conta " + numeroOrigem + " para conta " + numeroDestino + ".");
        }
    }

    public void consultarSaldo(int numeroConta) {
        Conta conta = buscarConta(numeroConta);

        if (conta == null) {
            System.out.println("  ✗ Conta não encontrada.");
            return;
        }

        System.out.printf("   Saldo da conta %d (%s): R$ %.2f%n",
                numeroConta, conta.getTitular(), conta.getSaldo());
    }

    public void aplicarRendimento(int numeroConta) {
        Conta conta = buscarConta(numeroConta);
        if (conta == null) {
            System.out.println("  ✗ Conta não encontrada.");
            return;
        }
        conta.calcularRendimento();
    }

    public void exibirHistorico(int numeroConta) {
        Conta conta = buscarConta(numeroConta);

        if (conta == null) {
            System.out.println("  ✗ Conta não encontrada.");
            return;
        }
        conta.exibirHistorico();
    }

    public void calcularTributosContaCorrente() {
        CalculadoraDeImposto calc = new CalculadoraDeImposto();

        System.out.println();
        System.out.println("  Contas Correntes tributáveis:");
        System.out.println();

        for (Conta c : contas) {
            if (c instanceof Tributavel t) {
                calc.registrarTributo(t);
                System.out.printf("  • Conta %d (%s): tributo = R$ %.2f%n",
                        c.getNumeroConta(), c.getTitular(), t.calcularTributo());
            }
        }

        if (calc.totalRegistrados() == 0) {
            System.out.println("  Nenhuma conta corrente cadastrada.");
            return;
        }

        System.out.println();
        System.out.printf("  Total de tributos a recolher: R$ %.2f  (%d conta(s))%n",
                calc.calcularImpostos(), calc.totalRegistrados());
    }

    private final Gerente gerentePadrao = new Gerente("Davi França", "13589!", "001");

    public Gerente getGerentePadrao() {
        return gerentePadrao;
    }

    private String truncar(String texto, int max) {
        return texto.length() <= max ? texto : texto.substring(0, max - 1) + "…";
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Conta> getContas() {
        return contas;
    }

    public int totalContas() {
        return contas.size();
    }
}
