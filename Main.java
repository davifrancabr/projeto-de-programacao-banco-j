import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Banco  banco = new Banco("Banco J");

    public static void main(String[] args) {
        cabecalho("Seja bem vindo ao " + banco.getNome());

        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção");
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n  Obrigado por utilizar o " + banco.getNome() + ". Até breve!\n");
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════╗");
        System.out.printf ("  ║ %-27s  ║%n", "★   " + banco.getNome().toUpperCase());
        System.out.println("  ╠══════════════════════════════╣");
        System.out.println("  ║  1 - Criar conta             ║");
        System.out.println("  ║  2 - Listar contas           ║");
        System.out.println("  ║  3 - Depositar               ║");
        System.out.println("  ║  4 - Sacar                   ║");
        System.out.println("  ║  5 - Transferir              ║");
        System.out.println("  ║  6 - Consultar saldo         ║");
        System.out.println("  ║  7 - Aplicar rendimento      ║");
        System.out.println("  ║  8 - Histórico de operações  ║");
        System.out.println("  ║  9 - Excluir conta           ║");
        System.out.println("  ║  10 - Calcular tributos      ║");
        System.out.println("  ║  11 - Autenticar gerente     ║");
        System.out.println("  ║  0 - Sair                    ║");
        System.out.println("  ╚══════════════════════════════╝");
    }

    private static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> criarConta();
            case 2 -> listarContas();
            case 3 -> depositar();
            case 4 -> sacar();
            case 5 -> transferir();
            case 6 -> consultarSaldo();
            case 7 -> aplicarRendimento();
            case 8 -> exibirHistorico();
            case 9 -> excluirConta();
            case 10 -> calcularTributos();
            case 11 -> autenticarGerente();
            case 0 -> {}
            default -> System.out.println("\n  ✗ Opção inválida. Tente novamente.");
        }
    }

    private static void criarConta() {
        cabecalho("CRIAR CONTA");

        String titular = lerTexto("Nome do titular");
        if (titular.isBlank()) {
            System.out.println("  ✗ Nome do titular não pode ser vazio.");
            return;
        }

        double saldoInicial = lerDouble("Saldo inicial (R$)");
        if (saldoInicial < 0) {
            System.out.println("  ✗ O saldo inicial não pode ser negativo");
            return;
        }

        System.out.println();
        System.out.println("  Tipo de conta:");
        System.out.println("  1 - Corrente");
        System.out.println("  2 - Poupança");
        int tipo = lerInteiro("Escolha o tipo");

        Conta novaConta;
        switch (tipo) {
            case 1 -> novaConta = new ContaCorrente(titular, saldoInicial);
            case 2 -> novaConta = new ContaPoupanca(titular, saldoInicial);
            default -> {
                System.out.println("  ✗ Tipo de conta inválido.");
                return;
            }
        }

        banco.cadastrarConta(novaConta);
        System.out.println();
        System.out.println("  ✓ Conta criada com sucesso!");
        System.out.println("  Número da conta : " + novaConta.getNumeroConta());
        System.out.println("  Titular         : " + novaConta.getTitular());
        System.out.println("  Tipo            : " + novaConta.getTipo());
        System.out.printf ("  Saldo inicial   : R$ %.2f%n", novaConta.getSaldo());
    }

    private static void listarContas() {
        cabecalho("CONTAS CADASTRADAS (" + banco.totalContas() + ")");
        banco.listarContas();
    }

    private static void depositar() {
        cabecalho(" DEPÓSITO");
        if (!verificarContas()) return;

        int numero = lerInteiro("Número da conta");
        double valor = lerDouble("Valor do depósito (R$)");

        System.out.println();
        banco.depositar(numero, valor);
    }

    private static void sacar() {
        cabecalho("SAQUE");

        if (!verificarContas()) return;

        int numero = lerInteiro("Número da conta");
        double valor = lerDouble("Valor do saque (R$)");

        System.out.println();
        banco.sacar(numero, valor);
    }

    private static void transferir() {
        cabecalho("TRANSFERÊNCIA");
        if (!verificarContas()) return;

        if (banco.totalContas() < 2) {
            System.out.println("  ✗ São necessárias pelo menos 2 contas para realizar uma transferência.");
            return;
        }

        int origem = lerInteiro("Número da conta de origem");
        int destino = lerInteiro("Número da conta de destino");
        double valor = lerDouble("Valor à transferir (R$)");

        System.out.println();
        banco.transferir(origem, destino, valor);
    }

    private static void consultarSaldo() {
        cabecalho("CONSULTA DE SALDO");
        if (!verificarContas()) return;

        int numero = lerInteiro("Número da conta");
        System.out.println();
        banco.consultarSaldo(numero);
    }

    private static void aplicarRendimento() {
        cabecalho("APLICAR RENDIMENTO / TAXA");
        if (!verificarContas()) return;

        int numero = lerInteiro("Número da conta");
        System.out.println();
        banco.aplicarRendimento(numero);
    }

    private static void exibirHistorico() {
        cabecalho("HISTÓRICO DE OPERAÇÕES");
        if (!verificarContas()) return;

        int numero = lerInteiro("Número da conta");
        banco.exibirHistorico(numero);
    }

    private static void excluirConta() {
        cabecalho("EXCLUIR CONTA");
        if (!verificarContas()) return;

        int numero = lerInteiro("Número da conta à excluir");
        Conta conta = banco.buscarConta(numero);

        if (conta == null) {
            System.out.println("  ✗ Conta não encontrada.");
            return;
        }

        System.out.println();
        System.out.println(" Você está prestes a excluir:");
        conta.exibirDados();

        if (conta.getSaldo() > 0) {
            System.out.printf("%n AVISO: a conta possui saldo de R$ %.2f.%n", conta.getSaldo());
        }

        String confirmacao = lerTexto("Confirmar exclusão? (s/n)");
        if (confirmacao.equalsIgnoreCase("s")) {
            banco.removerConta(numero);
            System.out.println(" Conta " + numero + " excluída com sucesso.");
        } else {
            System.out.println(" Exclusão cancelada.");
        }
    }

    private static void calcularTributos() {
        cabecalho("CALCULAR TRIBUTOS — CONTAS CORRENTES");

        if (!verificarContas()) return;
        banco.calcularTributosContaCorrente();
    }

    private static void autenticarGerente(){
        cabecalho("AUTENTICAÇÃO DE GERENTE");

        Gerente gerente = banco.getGerentePadrao();
        System.out.println("  Gerente: " + gerente.getNome() + " | Agência: " + gerente.getAgencia());
        System.out.println();

        int tentativas = 0;
        boolean autenticado = false;

        while (tentativas < 3 && !autenticado) {
            String senha = lerTexto("Senha");

            autenticado = gerente.autenticar(senha);

            if (autenticado) {
                System.out.println("  ✓ Acesso autorizado. Bem-vindo, " + gerente.getNome() + "!");
            } else {
                tentativas++;
                int restantes = 3 - tentativas;

                if (restantes > 0 ) {
                    System.out.println("  ✗ Senha incorreta. " + restantes + " tentativa(s) restante(s).");
                } else {
                    System.out.println("  ✗ Número máximo de tentativas atingido. Acesso bloqueado.");
                }
            }
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.println("    " + mensagem + ":   ");
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  ✗ Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.println("    " + mensagem + ":    ");

            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("  ✗ Entrada inválida. Digite um valor numérico (ex.: 150.00)");

            }
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.println("  " + mensagem + ":  ");
        return scanner.nextLine().trim();
    }

    private static void cabecalho(String titulo) {
        System.out.println();
        System.out.println("  ══════════════════════════════════");
        System.out.println("    " + titulo);
        System.out.println("  ══════════════════════════════════");
    }

    private static boolean verificarContas() {
        if (banco.totalContas() == 0) {
            System.out.println("  ✗ Nenhuma conta cadastrada. Crie uma conta primeiro.");
            return false;
        }
        banco.listarContas();
        return true;
    }
}