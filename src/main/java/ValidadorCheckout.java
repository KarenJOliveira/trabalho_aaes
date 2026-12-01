public abstract class ValidadorCheckout {
    private ValidadorCheckout proximo;

    public ValidadorCheckout definirProximo(ValidadorCheckout proximo)
    {
        this.proximo = proximo;
        return this;
    }

    public abstract boolean validar(Carrinho carrinho, Cliente cliente,
                        Pagamento pagamento);

    protected boolean validarProximo(Carrinho carrinho, Cliente cliente,
                                     Pagamento pagamento)
    {
        if(proximo == null)
        {
            return true;
        }
        return proximo.validar(carrinho,cliente,pagamento);
    }

}
