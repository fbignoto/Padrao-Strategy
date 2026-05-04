package padroescomportamentais.strategy;

public class PagamentoCartaoCredito implements FormaPagamento {

    private static final double LIMITE = 5000.00;

    public boolean pagar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        if (valor > LIMITE) {
            throw new IllegalArgumentException("Limite excedido");
        }
        return true;
    }
}
