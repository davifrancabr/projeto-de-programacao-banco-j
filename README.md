# Banco J

- **Nome:** Davi Cavalcante França
- **Matricula:** 2671244
- **Disciplina:** Projeto de Programação
- **Professor:** Amaury Nogueira Neto

---

## Explicação da Arquitetura

### Por que `Conta` é abstrata?

`Conta` é abstrata porque ela representa um conceito genérico: não existe uma "conta" sem tipo definido no mundo real. Toda conta precisa ser corrente ou poupança. O método `calcularRendimento()` é declarado como abstrato porque cada subtipo calcula de forma diferente — a poupança aplica juros enquanto a corrente desconta uma taxa de manutenção. Deixar `Conta` abstrata garante que nenhum objeto seja criado sem implementar essas regras específicas.

### Por que `Tributavel` é uma interface?

Interfaces representam capacidades, não hierarquia. `Tributavel` não diz "o que algo é", mas sim "o que algo pode fazer". Usando uma interface, é possível aplicar tributos a qualquer entidade do sistema — não apenas contas — sem forçar uma relação de herança. Um seguro, um fundo ou qualquer outro produto financeiro poderia implementar `Tributavel` sem nenhuma mudança na `CalculadoraDeImposto`.

### Como ocorre o polimorfismo no cálculo de imposto?

Na classe `Banco`, o método `calcularTributosContasCorrente()` percorre todas as contas e verifica se implementam `Tributavel`. Quando encontra uma, passa para a `CalculadoraDeImposto` via `registrarTributo(Tributavel t)`. A calculadora acumula os valores chamando `calcularTributo()` em cada objeto — sem saber se é `ContaCorrente` ou qualquer outro tipo futuro. Isso é polimorfismo: o mesmo método produz comportamentos diferentes dependendo de quem o implementa.

---

## Como compilar e executar

### Pré-requisito
JDK 17 ou superior instalado.

### Compilar

```bash
cd bancoj
javac *.java
```

### Executar

```bash
java Main
```

---

## Exemplo de Execução

```
══════════════════════════════════════
  Seja bem-vindo ao Banco J
══════════════════════════════════════

  ╔══════════════════════════════════╗
  ║  ★  BANCO J                      ║
  ╠══════════════════════════════════╣
  ║   1  - Criar conta               ║
  ║   2  - Listar contas             ║
  ...
  ╚══════════════════════════════════╝

    Escolha uma opção: 1

══════════════════════════════════════
  CRIAR CONTA
══════════════════════════════════════
    Nome do titular: João Silva
    Saldo inicial (R$): 1000

  Tipo de conta:
  1 - Corrente
  2 - Poupança
    Escolha o tipo: 1

  ✓ Conta criada com sucesso!
  Número da conta : 10001
  Titular         : João Silva
  Tipo            : Conta Corrente
  Saldo inicial   : R$ 1000,00

    Escolha uma opção: 10

══════════════════════════════════════
  CALCULAR TRIBUTOS — CONTAS CORRENTES
══════════════════════════════════════

  Contas Correntes tributáveis:

  • Conta 10001 (João Silva): tributo = R$ 5,00

  Total de tributos a recolher: R$ 5,00  (1 conta(s))

    Escolha uma opção: 11

══════════════════════════════════════
  AUTENTICAÇÃO DE GERENTE
══════════════════════════════════════
  Gerente: Davi França | Agência: 001

    Senha: 13589!
  ✓ Acesso autorizado. Bem-vindo, Davi França!
```

---

## Estrutura do Projeto

```
bancoj/
│
├── Main.java               # menu e ponto de entrada
├── Banco.java              # gerencia a lista de contas
│
├── Conta.java              # classe abstrata base
├── ContaCorrente.java      # implementa Tributavel
├── ContaPoupanca.java      # sem tributo
│
├── Tributavel.java         # interface: calcularTributo()
├── CalculadoraDeImposto.java  # acumula tributos via polimorfismo
│
├── Autenticavel.java       # interface: autenticar(senha)
├── Funcionario.java        # implementa Autenticavel
└── Gerente.java            # herda de Funcionario
```

---

## Conceitos demonstrados

| Conceito              | Onde aparece                                              |
|-----------------------|-----------------------------------------------------------|
| Abstração             | `Conta` — classe abstrata com método abstrato             |
| Herança               | `ContaCorrente`, `ContaPoupanca`, `Gerente`               |
| Polimorfismo          | `CalculadoraDeImposto` opera sobre `Tributavel`           |
| Interfaces            | `Tributavel` e `Autenticavel`                             |
| Reutilização          | `depositar`, `sacar`, `transferir` herdados por todos     |
| Estruturas dinâmicas  | `ArrayList<Conta>` no `Banco`                             |
