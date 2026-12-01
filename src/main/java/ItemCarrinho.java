public class ItemCarrinho {
    private Produto produto;
    private int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto inválido.");
        }
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida.");
        }
        this.quantidade = quantidade;
    }

    public float calcularSubtotal()
    {
        return produto.getPreco() * quantidade;
    }

    public void aumentarQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida.");
        }

        this.quantidade += quantidade;
    }

    public void diminuirQuantidade(int quantidade) {
        if (quantidade <= 0 || quantidade > this.quantidade) {
            throw new IllegalArgumentException("Quantidade inválida.");
        }

        this.quantidade -= quantidade;
    }
}
