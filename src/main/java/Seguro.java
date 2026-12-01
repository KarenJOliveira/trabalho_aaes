public class Seguro extends PedidoDecorator {
    private static final float valor = 50.0f;

    public Seguro(Pedido pedido)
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
        return "Seguro";
    }
}
