public class TaxaContaPremium implements TaxaStrategy {
    private static final double TAXA_MENSAL = 35.00;
    private static final double CASHBACK = 0.02; // 2% cashback

    @Override
    public double calcularTaxa(double valor) {
        return TAXA_MENSAL - (valor * CASHBACK); // desconta cashback
    }

    @Override
    public String getDescricao() {
        return "Conta Premium: R$35,00/mes com 2% cashback nos saques";
    }
}
