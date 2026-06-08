public class SeguroDecorator extends ContaDecorator {
    private static final double TAXA_SEGURO = 15.00;

    public SeguroDecorator(Conta conta) {
        super(conta);
    }

    @Override
    public String getDescricao() {
        return contaDecorada.getDescricao() + " + Seguro";
    }

    @Override
    public double getTaxa() {
        return contaDecorada.getTaxa() + TAXA_SEGURO;
    }

    @Override
    public void exibirDetalhes() {
        contaDecorada.exibirDetalhes();
        System.out.printf("  [+] Seguro bancario  : R$ %.2f/mes%n", TAXA_SEGURO);
    }
}
