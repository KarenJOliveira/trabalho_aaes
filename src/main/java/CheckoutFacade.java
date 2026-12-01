final class CheckoutFacade {

    private CheckoutFacade()
    {
    }

    static boolean validarDadosCompra(Carrinho carrinho, Cliente cliente, Pagamento pagamento)
    {
        ValidadorCheckout validadorCarrinho =
                new ValidadorCarrinho();

        ValidadorCheckout validadorCliente = new ValidadorCliente();
        validadorCarrinho.definirProximo(validadorCliente);
        validadorCliente.definirProximo(new ValidadorPagamento());
        return validadorCarrinho.validar(carrinho, cliente, pagamento);
    }

    static Pedido finalizarCompra(Carrinho carrinho,
                                  Cliente cliente,
                                  Pagamento pagamento)
    {
        return finalizarCompra(new Pedido(carrinho), carrinho, cliente, pagamento);
    }

    static Pedido finalizarCompra(Pedido pedido,
                                  Carrinho carrinho,
                                  Cliente cliente,
                                  Pagamento pagamento)
    {
        try {
            boolean pago = pagamento.pagar(pedido.calcularTotal());
            if (!pago) {
                throw new IllegalArgumentException("Pagamento não aprovado.");
            }
            pedido.pagar();
            carrinho.limpar();
        }
        catch (RuntimeException e)
        {
            throw new IllegalArgumentException("Não foi possível concluir o pedido: " + e.getMessage());
        }
        return pedido;
    }

}
