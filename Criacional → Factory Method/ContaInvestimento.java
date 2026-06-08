public class ContaInvestimento implements Conta {
    private String titular;
    private double saldo;
    private static final double TAXA_ADMIN = 0.02;

    public ContaInvestimento(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }

    @Override
    public void depositar(double valor) {
        double taxa = valor * TAXA_ADMIN;
        saldo += (valor - taxa);
        System.out.printf("[Investimento] Deposito de R$ %.2f | Taxa: R$ %.2f | Liquido: R$ %.2f%n",
                valor, taxa, valor - taxa);
    }

    @Override
    public void sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.printf("[Investimento] Resgate de R$ %.2f realizado.%n", valor);
        } else {
            System.out.println("[Investimento] Saldo insuficiente para resgate.");
        }
    }

    @Override
    public void exibirSaldo() {
        System.out.printf("[Investimento] Titular: %s | Saldo: R$ %.2f | Taxa admin: %.0f%%%n",
                titular, saldo, TAXA_ADMIN * 100);
    }

    @Override
    public String getTipo() { return "Conta Investimento"; }
}
