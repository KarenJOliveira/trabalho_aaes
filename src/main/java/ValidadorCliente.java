public class ValidadorCliente extends ValidadorCheckout{

    @Override
    public boolean validar(Carrinho carrinho, Cliente cliente, Pagamento pagamento) {
        if(cliente == null)
        {
            throw new IllegalArgumentException("Cliente inválido");
        }
        return validarProximo(carrinho,cliente,pagamento);
    }
}
