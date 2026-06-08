public class ContaCorrenteFactory extends ContaFactory {
    @Override
    public Conta criarConta(String titular) {
        return new ContaCorrente(titular);
    }
}
