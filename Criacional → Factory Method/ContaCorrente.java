public class ContaCorrente implements Conta {
    private String titular;
    private double saldo;
    private double limite;

    public ContaCorrente(String titular) {
        this.titular = titular;
        this.saldo = 0;
        this.limite = 500.0;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
        System.out.printf("[Corrente] Deposito de R$ %.2f realizado.%n", valor);
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo + limite) {
            saldo -= valor;
            System.out.printf("[Corrente] Saque de R$ %.2f realizado.%n", valor);
        } else {
            System.out.println("[Corrente] Saldo insuficiente (limite incluido).");
        }
    }

    @Override
    public void exibirSaldo() {
        System.out.printf("[Corrente] Titular: %s | Saldo: R$ %.2f | Limite: R$ %.2f%n",
                titular, saldo, limite);
    }

    @Override
    public String getTipo() { return "Conta Corrente"; }
}
