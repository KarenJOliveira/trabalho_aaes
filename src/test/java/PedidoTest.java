import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PedidoTest {

    @Test
    void iniciaNoEstadoCriado() {
        assertEquals("Criado", novoPedido().getEstado().getEstado());
    }

    @Test
    void preservaItensDoCarrinho() {
        assertEquals("Livro - 1\n", novoPedido().toString());
    }

    @Test
    void preservaTotalDoCarrinho() {
        assertEquals(30.0f, novoPedido().calcularTotal(), 0.001f);
    }

    @Test
    void naoPermiteEnviarAntesDePagar() {
        assertFalse(novoPedido().enviar());
    }

    @Test
    void permitePagarPedidoCriado() {
        assertTrue(novoPedido().pagar());
    }

    @Test
    void mudaParaPagoDepoisDoPagamento() {
        Pedido pedido = novoPedido();
        pedido.pagar();

        assertEquals("Pago", pedido.getEstado().getEstado());
    }

    @Test
    void permiteCancelarPedidoCriado() {
        assertTrue(novoPedido().cancelar());
    }

    @Test
    void mudaParaCanceladoDepoisDoCancelamento() {
        Pedido pedido = novoPedido();
        pedido.cancelar();

        assertEquals("Cancelado", pedido.getEstado().getEstado());
    }

    @Test
    void naoPermitePagarPedidoCancelado() {
        Pedido pedido = novoPedido();
        pedido.cancelar();

        assertFalse(pedido.pagar());
    }

    @Test
    void naoPermiteCancelarPedidoPago() {
        Pedido pedido = novoPedido();
        pedido.pagar();

        assertFalse(pedido.cancelar());
    }

    @Test
    void permiteEnviarPedidoPago() {
        Pedido pedido = novoPedido();
        pedido.pagar();

        assertTrue(pedido.enviar());
    }

    @Test
    void mudaParaEnviadoDepoisDoEnvio() {
        Pedido pedido = novoPedido();
        pedido.pagar();
        pedido.enviar();

        assertEquals("Enviado", pedido.getEstado().getEstado());
    }

    @Test
    void naoPermiteEntregarPedidoCriado() {
        assertFalse(novoPedido().entregar());
    }

    @Test
    void permiteEntregarPedidoEnviado() {
        Pedido pedido = novoPedido();
        pedido.pagar();
        pedido.enviar();

        assertTrue(pedido.entregar());
    }

    @Test
    void mudaParaEntregueDepoisDaEntrega() {
        Pedido pedido = novoPedido();
        pedido.pagar();
        pedido.enviar();
        pedido.entregar();

        assertEquals("Entregue", pedido.getEstado().getEstado());
    }

    @Test
    void naoPermiteEntregarPedidoMaisDeUmaVez() {
        Pedido pedido = novoPedido();
        pedido.pagar();
        pedido.enviar();
        pedido.entregar();

        assertFalse(pedido.entregar());
    }

    private Pedido novoPedido() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarProduto(new Produto(1, "Livro", 20.0f), 1);
        return new Pedido(carrinho);
    }
}
