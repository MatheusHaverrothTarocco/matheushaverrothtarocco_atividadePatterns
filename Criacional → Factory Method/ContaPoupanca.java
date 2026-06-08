public class ContaPoupanca implements Conta {
    private String titular;
    private double saldo;
    private static final double TAXA_RENDIMENTO = 0.005;

    public ContaPoupanca(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
        System.out.printf("[Poupanca] Deposito de R$ %.2f realizado.%n", valor);
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.printf("[Poupanca] Saque de R$ %.2f realizado.%n", valor);
        } else {
            System.out.println("[Poupanca] Saldo insuficiente.");
        }
    }

    public void aplicarRendimento() {
        double rendimento = saldo * TAXA_RENDIMENTO;
        saldo += rendimento;
        System.out.printf("[Poupanca] Rendimento de R$ %.2f aplicado.%n", rendimento);
    }

    @Override
    public void exibirSaldo() {
        System.out.printf("[Poupanca] Titular: %s | Saldo: R$ %.2f | Taxa: %.1f%%%n",
                titular, saldo, TAXA_RENDIMENTO * 100);
    }

    @Override
    public String getTipo() { return "Conta Poupanca"; }
}
