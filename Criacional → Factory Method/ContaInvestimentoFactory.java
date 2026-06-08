public class ContaInvestimentoFactory extends ContaFactory {
    @Override
    public Conta criarConta(String titular) {
        return new ContaInvestimento(titular);
    }
}
