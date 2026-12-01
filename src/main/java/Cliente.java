import java.util.Observable;
import java.util.Observer;

public class Cliente implements Observer {
    private String ultimoPedido;

    public void adicionarObserver(Pedido pedido)
    {
        pedido.addObserver(this);
    }

    @Override
    public void update(Observable pedido, Object arg) {
        this.ultimoPedido = pedido.toString();
    }
}
