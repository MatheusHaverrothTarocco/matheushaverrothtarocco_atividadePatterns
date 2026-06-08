public class TaxaContaCorrente implements TaxaStrategy {
    private static final double TAXA_MENSAL = 12.00;
    private static final double TAXA_SAQUE = 0.02; // 2% por saque

    @Override
    public double calcularTaxa(double valor) {
        return TAXA_MENSAL + (valor * TAXA_SAQUE);
    }

    @Override
    public String getDescricao() {
        return "Conta Corrente: R$12,00/mes + 2% por saque";
    }
}
