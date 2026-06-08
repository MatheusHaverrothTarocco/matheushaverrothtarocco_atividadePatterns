public class ContaPoupancaFactory extends ContaFactory {
    @Override
    public Conta criarConta(String titular) {
        return new ContaPoupanca(titular);
    }
}
