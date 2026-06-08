public class TaxaContaPoupanca implements TaxaStrategy {
    private static final double RENDIMENTO = 0.005; // 0,5% ao mes

    @Override
    public double calcularTaxa(double valor) {
        return -(valor * RENDIMENTO); // retorna negativo = ganho
    }

    @Override
    public String getDescricao() {
        return "Conta Poupanca: rendimento de 0,5% ao mes (sem taxas)";
    }
}
