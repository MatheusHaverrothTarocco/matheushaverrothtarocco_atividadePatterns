public class ContaBase implements Conta {
    private String titular;
    private String tipo;
    private double saldo;

    public ContaBase(String titular, String tipo) {
        this.titular = titular;
        this.tipo = tipo;
        this.saldo = 0;
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.printf("  Deposito de R$ %.2f realizado.%n", valor);
    }

    public boolean sacar(double valor) {
        if (valor <= saldo) {
            saldo -= valor;
            System.out.printf("  Saque de R$ %.2f realizado.%n", valor);
            return true;
        }
        System.out.println("  Saldo insuficiente.");
        return false;
    }

    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }

    @Override
    public String getDescricao() { return tipo; }

    @Override
    public double getTaxa() { return 0; }

    @Override
    public void exibirDetalhes() {
        System.out.println("  Titular : " + titular);
        System.out.println("  Tipo    : " + getDescricao());
        System.out.printf ("  Saldo   : R$ %.2f%n", saldo);
        System.out.printf ("  Taxas   : R$ %.2f/mes%n", getTaxa());
    }
}
