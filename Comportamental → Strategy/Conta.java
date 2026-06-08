public class Conta {
    private String titular;
    private String cpf;
    private double saldo;
    private TaxaStrategy strategy;

    public Conta(String titular, String cpf, TaxaStrategy strategy) {
        this.titular = titular;
        this.cpf = cpf;
        this.saldo = 0;
        this.strategy = strategy;
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.printf("  Deposito de R$ %.2f realizado.%n", valor);
    }

    public void sacar(double valor) {
        double taxa = strategy.calcularTaxa(valor);
        double total = valor + taxa;

        if (taxa < 0) {
            // cashback ou rendimento
            System.out.printf("  Saque de R$ %.2f | Cashback: R$ %.2f%n", valor, Math.abs(taxa));
            total = valor + taxa; // desconta o cashback
        } else if (taxa > 0) {
            System.out.printf("  Saque de R$ %.2f | Taxa: R$ %.2f | Total descontado: R$ %.2f%n", valor, taxa, total);
        } else {
            System.out.printf("  Saque de R$ %.2f (sem taxa).%n", valor);
        }

        if (total <= saldo) {
            saldo -= total;
        } else {
            System.out.println("  Saldo insuficiente.");
        }
    }

    // Troca de strategy em tempo de execucao
    public void mudarTipoConta(TaxaStrategy novaStrategy) {
        System.out.println("  Tipo alterado de [" + strategy.getDescricao() + "]");
        this.strategy = novaStrategy;
        System.out.println("  para [" + strategy.getDescricao() + "]");
    }

    public void exibirDetalhes() {
        System.out.println("  Titular  : " + titular);
        System.out.println("  CPF      : " + cpf);
        System.out.printf ("  Saldo    : R$ %.2f%n", saldo);
        System.out.println("  Plano    : " + strategy.getDescricao());
    }

    public String getTitular() { return titular; }
}
