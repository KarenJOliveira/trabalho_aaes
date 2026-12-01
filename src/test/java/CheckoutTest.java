import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CheckoutTest {

    @Test
    void validaCompraComCarrinhoClienteEPagamento() {
        assertTrue(new Checkout().validarCompra(
                carrinhoComProduto(), new Cliente(), cartaoValido()));
    }

    @Test
    void rejeitaCarrinhoVazio() {
        assertThrows(IllegalArgumentException.class, () ->
                new Checkout().validarCompra(new Carrinho(), new Cliente(), cartaoValido()));
    }

    @Test
    void rejeitaClienteAusente() {
        assertThrows(IllegalArgumentException.class, () ->
                new Checkout().validarCompra(carrinhoComProduto(), null, cartaoValido()));
    }

    @Test
    void rejeitaPagamentoAusente() {
        assertThrows(IllegalArgumentException.class, () ->
                new Checkout().validarCompra(carrinhoComProduto(), new Cliente(), null));
    }

    @Test
    void finalizaPedidoPago() {
        Pedido pedido = new Checkout().finalizarCompra(
                carrinhoComProduto(), new Cliente(), cartaoValido());

        assertEquals("Pago", pedido.getEstado().getEstado());
    }

    @Test
    void cobraSubtotalEFrete() {
        float[] valorCobrado = new float[1];
        Pagamento pagamento = valor -> {
            valorCobrado[0] = valor;
            return true;
        };

        new Checkout().finalizarCompra(carrinhoComProduto(), new Cliente(), pagamento);

        assertEquals(30.0f, valorCobrado[0], 0.001f);
    }

    @Test
    void esvaziaCarrinhoAposPagamentoAprovado() {
        Carrinho carrinho = carrinhoComProduto();

        new Checkout().finalizarCompra(carrinho, new Cliente(), cartaoValido());

        assertTrue(carrinho.estaVazio());
    }

    @Test
    void pedidoFinalizadoPreservaOsItensDoCarrinho() {
        Pedido pedido = new Checkout().finalizarCompra(
                carrinhoComProduto(), new Cliente(), cartaoValido());

        assertEquals("Livro - 1\n", pedido.toString());
    }

    @Test
    void pagamentoRecusadoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Checkout().finalizarCompra(
                        carrinhoComProduto(), new Cliente(), valor -> false));
    }

    @Test
    void pagamentoRecusadoNaoEsvaziaCarrinho() {
        Carrinho carrinho = carrinhoComProduto();

        assertTrue(carrinhoPermaneceAposPagamentoRecusado(carrinho));
    }

    @Test
    void cartaoInvalidoImpedeFinalizacao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Checkout().finalizarCompra(
                        carrinhoComProduto(), new Cliente(), new PagamentoCartao("123")));
    }

    @Test
    void pixValidoPermiteFinalizacao() {
        Pedido pedido = new Checkout().finalizarCompra(
                carrinhoComProduto(), new Cliente(),
                new PagamentoPix("12345678901234567890123456789012"));

        assertEquals("Pago", pedido.getEstado().getEstado());
    }

    @Test
    void pixSemChaveImpedeFinalizacao() {
        assertThrows(IllegalArgumentException.class, () ->
                new Checkout().finalizarCompra(
                        carrinhoComProduto(), new Cliente(), new PagamentoPix()));
    }

    @Test
    void decoradoresSomamSeusCustosAoValorCobrado() {
        Carrinho carrinho = carrinhoComProduto();
        Pedido pedido = new Seguro(new EmbalagemPresente(new Pedido(carrinho)));
        float[] valorCobrado = new float[1];
        Pagamento pagamento = valor -> {
            valorCobrado[0] = valor;
            return true;
        };

        new Checkout().finalizarCompra(pedido, carrinho, new Cliente(), pagamento);

        assertEquals(90.0f, valorCobrado[0], 0.001f);
    }

    @Test
    void checkoutRetornaPedidoComEmbalagemPresente() {
        assertTrue(pedidoComDecoradores().toString().contains("Embalagem presente - R$ 10.0"));
    }

    @Test
    void checkoutRetornaPedidoComSeguro() {
        assertTrue(pedidoComDecoradores().toString().contains("Seguro - R$ 50.0"));
    }

    private Pedido pedidoComDecoradores() {
        Carrinho carrinho = carrinhoComProduto();
        Pedido pedido = new Seguro(new EmbalagemPresente(new Pedido(carrinho)));
        return new Checkout().finalizarCompra(pedido, carrinho, new Cliente(), valor -> true);
    }

    private boolean carrinhoPermaneceAposPagamentoRecusado(Carrinho carrinho) {
        try {
            new Checkout().finalizarCompra(carrinho, new Cliente(), valor -> false);
        } catch (IllegalArgumentException e) {
            return !carrinho.estaVazio();
        }
        return false;
    }

    private Carrinho carrinhoComProduto() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarProduto(new Produto(1, "Livro", 20.0f), 1);
        return carrinho;
    }

    private Pagamento cartaoValido() {
        return new PagamentoCartao("1234567890123456");
    }
}
