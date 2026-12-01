import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Carrinho implements Iterable<ItemCarrinho>{
    private List<ItemCarrinho> itens;
    private FreteStrategy freteStrategy;

    public Carrinho() {
        this.itens = new ArrayList<>();
        this.freteStrategy = new FreteComum();
    }

    public void adicionarProduto(Produto produto, int quantidade)
    {
        ItemCarrinho itemCarrinho = new ItemCarrinho(produto,quantidade);
        itens.add(itemCarrinho);
    }

    public void removerProduto(Produto produto)
    {
        if (produto == null)
        {
            throw new IllegalArgumentException("Produto inválido");
        }

        boolean removido = itens.removeIf(
                item -> item.getProduto().equals(produto)
        );

        if (!removido) {
            throw new IllegalArgumentException("Produto não encontrado no carrinho.");
        }
    }

    public void alterarQuantidade(Produto produto, int quantidade) {
        for (ItemCarrinho item : itens) {
            if (item.getProduto().equals(produto)) {
                if (quantidade <= 0) {
                    removerProduto(produto);
                } else {
                    item.diminuirQuantidade(item.getQuantidade());
                    item.aumentarQuantidade(quantidade);
                }

                return;
            }
        }

        throw new IllegalArgumentException("Produto não encontrado no carrinho.");
    }

    public float calcularSubtotal() {
        float subtotal = 0;

        for (ItemCarrinho item : itens) {
            subtotal += item.calcularSubtotal();
        }

        return subtotal;
    }

    public void limpar() {
        itens.clear();
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public float calcularFrete() {
        return freteStrategy.calcularFrete(calcularSubtotal());
    }

    public float calcularTotal() {
        return calcularSubtotal() + calcularFrete();
    }

    public String imprimirCarrinho()
    {
        String lista = "";
        for(ItemCarrinho item : itens)
        {
            lista += item.getProduto().getNome() + " - " + item.getQuantidade() + "\n";
        }
        return lista;
    }

    public Iterator<ItemCarrinho> iterator()
    {
        return itens.iterator();
    }
}
