public class TaxaContaUniversitaria implements TaxaStrategy {

    @Override
    public double calcularTaxa(double valor) {
        return 0; // isenta de taxas
    }

    @Override
    public String getDescricao() {
        return "Conta Universitaria: isenta de taxas";
    }
}
