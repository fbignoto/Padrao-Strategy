package padroescomportamentais.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void devePagarComPix() {
        Pedido pedido = new Pedido("Notebook", 2500.00);
        pedido.pagarComPix();
        assertTrue(pedido.isPago());
    }

    @Test
    void devePagarComCartaoCredito() {
        Pedido pedido = new Pedido("Celular", 1200.00);
        pedido.pagarComCartaoCredito();
        assertTrue(pedido.isPago());
    }

    @Test
    void devePagarComCartaoDebito() {
        Pedido pedido = new Pedido("Livro", 80.00);
        pedido.pagarComCartaoDebito();
        assertTrue(pedido.isPago());
    }

    @Test
    void devePagarComBoleto() {
        Pedido pedido = new Pedido("Televisão", 1500.00);
        pedido.pagarComBoleto();
        assertTrue(pedido.isPago());
    }

    @Test
    void naoDevePagarComValorInvalido() {
        try {
            Pedido pedido = new Pedido("Item", -10.00);
            pedido.pagarComPix();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Valor inválido", e.getMessage());
        }
    }

    @Test
    void naoDevePagarCartaoCreditoAcimaDoLimite() {
        try {
            Pedido pedido = new Pedido("Carro", 10000.00);
            pedido.pagarComCartaoCredito();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Limite excedido", e.getMessage());
        }
    }

    @Test
    void naoDevePagarCartaoDebitoSemSaldo() {
        try {
            Pedido pedido = new Pedido("Geladeira", 2000.00);
            pedido.pagarComCartaoDebito();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Saldo insuficiente", e.getMessage());
        }
    }
}
