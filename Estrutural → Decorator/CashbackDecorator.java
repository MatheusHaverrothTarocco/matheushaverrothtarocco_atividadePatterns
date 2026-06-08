public class CashbackDecorator extends ContaDecorator {
    private static final double TAXA_CASHBACK = 20.00;
    private static final double PERCENTUAL = 1.5;

    public CashbackDecorator(Conta conta) {
        super(conta);
    }

    @Override
    public String getDescricao() {
        return contaDecorada.getDescricao() + " + Cashback " + PERCENTUAL + "%";
    }

    @Override
    public double getTaxa() {
        return contaDecorada.getTaxa() + TAXA_CASHBACK;
    }

    @Override
    public void exibirDetalhes() {
        contaDecorada.exibirDetalhes();
        System.out.printf("  [+] Cashback %.1f%%     : R$ %.2f/mes%n", PERCENTUAL, TAXA_CASHBACK);
    }
}
