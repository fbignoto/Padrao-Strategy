package padroescomportamentais.strategy;

public class PagamentoBoleto implements FormaPagamento {

    public boolean pagar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        return true;
    }
}
