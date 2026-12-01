import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Pedido extends Observable {
    private int id;
    private List<ItemCarrinho> itens;
    private PedidoEstado estado;
    private float valorTotal;

    public Pedido(Carrinho carrinho)
    {
        this.estado = PedidoEstadoCriado.getInstance();
        this.itens = new ArrayList<>();
        this.valorTotal = carrinho.calcularTotal();
        for(ItemCarrinho item : carrinho)
        {
            itens.add(new ItemCarrinho(item.getProduto(), item.getQuantidade()));
        }
    }

    protected Pedido(Pedido pedido)
    {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido inválido.");
        }
        this.estado = pedido.getEstado();
        this.itens = pedido.itens;
        this.valorTotal = pedido.calcularTotal();
    }

    public float calcularTotal()
    {
        return valorTotal;
    }

    public void setEstado(PedidoEstado estado) {
        this.estado = estado;
    }

    public PedidoEstado getEstado()
    {
        return estado;
    }

    public boolean criar()
    {
        return estado.criar(this);
    }

    public boolean pagar()
    {
        return estado.pagar(this);
    }

    public boolean enviar()
    {
        return estado.enviar(this);
    }

    public boolean cancelar()
    {
        return estado.cancelar(this);
    }

    public boolean entregar()
    {
        return estado.entregar(this);
    }

    public void atualizarPedido()
    {
        setChanged();
        notifyObservers();
    }

    public String toString()
    {
        String lista = "";
        for(ItemCarrinho item : itens)
        {
            lista += item.getProduto().getNome() + " - " + item.getQuantidade() + "\n";
        }
        return lista;
    }

}
