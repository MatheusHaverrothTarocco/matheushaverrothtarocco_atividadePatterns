public abstract class ContaFactory {
    public abstract Conta criarConta(String titular);

    public Conta abrirConta(String titular) {
        Conta conta = criarConta(titular);
        System.out.println("✔ Conta criada: " + conta.getTipo() + " para " + titular);
        return conta;
    }
}
