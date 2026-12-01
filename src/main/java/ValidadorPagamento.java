public class ValidadorPagamento extends ValidadorCheckout{
    @Override
    public boolean validar(Carrinho carrinho, Cliente cliente, Pagamento pagamento) {
        if(pagamento == null)
        {
            throw new IllegalArgumentException("Forma de pagamento não informada");
        }
        return validarProximo(carrinho,cliente,pagamento);
    }
}
