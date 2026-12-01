public class ValidadorCarrinho extends ValidadorCheckout{

    @Override
    public boolean validar(Carrinho carrinho, Cliente cliente, Pagamento pagamento) {
        if(carrinho.estaVazio())
        {
            throw new IllegalArgumentException("O carrinho está vazio");
        }
        return validarProximo(carrinho,cliente,pagamento);
    }
}
