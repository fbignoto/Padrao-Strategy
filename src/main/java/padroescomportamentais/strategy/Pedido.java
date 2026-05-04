package padroescomportamentais.strategy;

public class Pedido {

    private String descricao;
    private double valor;
    private boolean pago;

    public Pedido(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public boolean isPago() {
        return pago;
    }

    public void pagarComPix() {
        Terminal terminal = new Terminal(valor);
        this.pago = terminal.processar(new PagamentoPix());
    }

    public void pagarComCartaoCredito() {
        Terminal terminal = new Terminal(valor);
        this.pago = terminal.processar(new PagamentoCartaoCredito());
    }

    public void pagarComCartaoDebito() {
        Terminal terminal = new Terminal(valor);
        this.pago = terminal.processar(new PagamentoCartaoDebito());
    }

    public void pagarComBoleto() {
        Terminal terminal = new Terminal(valor);
        this.pago = terminal.processar(new PagamentoBoleto());
    }
}
