public class EmbalagemPresente extends PedidoDecorator {
    private static final float valor = 10.0f;

    public EmbalagemPresente(Pedido pedido)
    {
        super(pedido);
    }

    @Override
    protected float getValorAdicional()
    {
        return valor;
    }

    @Override
    protected String getDescricaoAdicional()
    {
        return "Embalagem presente";
    }
}
