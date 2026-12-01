import java.util.Observer;

public abstract class PedidoDecorator extends Pedido {
    protected final Pedido pedido;

    protected PedidoDecorator(Pedido pedido)
    {
        super(pedido);
        this.pedido = pedido;
    }

    protected abstract float getValorAdicional();

    protected abstract String getDescricaoAdicional();

    @Override
    public float calcularTotal()
    {
        return pedido.calcularTotal() + getValorAdicional();
    }

    @Override
    public void setEstado(PedidoEstado estado)
    {
        pedido.setEstado(estado);
    }

    @Override
    public PedidoEstado getEstado()
    {
        return pedido.getEstado();
    }

    @Override
    public boolean criar()
    {
        return pedido.criar();
    }

    @Override
    public boolean pagar()
    {
        return pedido.pagar();
    }

    @Override
    public boolean enviar()
    {
        return pedido.enviar();
    }

    @Override
    public boolean cancelar()
    {
        return pedido.cancelar();
    }

    @Override
    public boolean entregar()
    {
        return pedido.entregar();
    }

    @Override
    public void atualizarPedido()
    {
        pedido.atualizarPedido();
    }

    @Override
    public synchronized void addObserver(Observer observer)
    {
        pedido.addObserver(observer);
    }

    @Override
    public synchronized void deleteObserver(Observer observer)
    {
        pedido.deleteObserver(observer);
    }

    @Override
    public synchronized void deleteObservers()
    {
        pedido.deleteObservers();
    }

    @Override
    public synchronized int countObservers()
    {
        return pedido.countObservers();
    }

    @Override
    public String toString()
    {
        return pedido.toString() + getDescricaoAdicional() + " - R$ "
                + getValorAdicional() + "\n";
    }
}
