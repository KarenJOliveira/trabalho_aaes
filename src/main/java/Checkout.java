public class Checkout {
    public boolean validarCompra(Carrinho carrinho, Cliente cliente, Pagamento pagamento)
    {
        return CheckoutFacade.validarDadosCompra(carrinho, cliente, pagamento);
    }

    public Pedido finalizarCompra(Carrinho carrinho, Cliente cliente, Pagamento pagamento)
    {
        return CheckoutFacade.finalizarCompra(carrinho,cliente,pagamento);
    }

    public Pedido finalizarCompra(Pedido pedido, Carrinho carrinho,
                                  Cliente cliente, Pagamento pagamento)
    {
        return CheckoutFacade.finalizarCompra(pedido, carrinho, cliente, pagamento);
    }
}
