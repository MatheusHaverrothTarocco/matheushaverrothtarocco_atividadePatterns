public abstract class ContaDecorator implements Conta {
    protected Conta contaDecorada;

    public ContaDecorator(Conta conta) {
        this.contaDecorada = conta;
    }

    @Override
    public String getDescricao() {
        return contaDecorada.getDescricao();
    }

    @Override
    public double getTaxa() {
        return contaDecorada.getTaxa();
    }

    @Override
    public void exibirDetalhes() {
        contaDecorada.exibirDetalhes();
    }
}
