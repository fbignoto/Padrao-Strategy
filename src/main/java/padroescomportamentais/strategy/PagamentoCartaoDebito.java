package padroescomportamentais.strategy;

public class PagamentoCartaoDebito implements FormaPagamento {

    private static final double SALDO = 1000.00;

    public boolean pagar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        if (valor > SALDO) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        return true;
    }
}
