package padroescomportamentais.strategy;

public class Terminal {

    private double valor;

    public Terminal(double valor) {
        this.valor = valor;
    }

    public boolean processar(FormaPagamento forma) {
        return forma.pagar(valor);
    }
}
