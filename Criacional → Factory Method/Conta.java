public interface Conta {
    void depositar(double valor);
    void sacar(double valor);
    void exibirSaldo();
    String getTipo();
}
