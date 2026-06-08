public class CartaoCreditoDecorator extends ContaDecorator {
    private static final double TAXA_CARTAO = 25.00;
    private double limite;

    public CartaoCreditoDecorator(Conta conta, double limite) {
        super(conta);
        this.limite = limite;
    }

    @Override
    public String getDescricao() {
        return contaDecorada.getDescricao() + " + Cartao de Credito";
    }

    @Override
    public double getTaxa() {
        return contaDecorada.getTaxa() + TAXA_CARTAO;
    }

    @Override
    public void exibirDetalhes() {
        contaDecorada.exibirDetalhes();
        System.out.printf("  [+] Cartao de Credito: R$ %.2f/mes (limite R$ %.2f)%n", TAXA_CARTAO, limite);
    }
}
