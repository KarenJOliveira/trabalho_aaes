import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CarrinhoTest {

    @Test
    void iniciaVazio() {
        assertTrue(new Carrinho().estaVazio());
    }

    @Test
    void adicionarProdutoDeixaCarrinhoNaoVazio() {
        Carrinho carrinho = new Carrinho();

        carrinho.adicionarProduto(new Produto(1, "Livro", 15.0f), 1);

        assertFalse(carrinho.estaVazio());
    }

    @Test
    void calculaSubtotalDosProdutos() {
        Carrinho carrinho = carrinhoComDoisProdutos();

        assertEquals(40.0f, carrinho.calcularSubtotal(), 0.001f);
    }

    @Test
    void calculaFreteComum() {
        Carrinho carrinho = carrinhoComDoisProdutos();

        assertEquals(10.0f, carrinho.calcularFrete(), 0.001f);
    }

    @Test
    void calculaTotalComSubtotalEFrete() {
        Carrinho carrinho = carrinhoComDoisProdutos();

        assertEquals(50.0f, carrinho.calcularTotal(), 0.001f);
    }

    @Test
    void alterarQuantidadeAtualizaSubtotal() {
        Carrinho carrinho = new Carrinho();
        Produto livro = new Produto(1, "Livro", 15.0f);
        carrinho.adicionarProduto(livro, 2);

        carrinho.alterarQuantidade(livro, 3);

        assertEquals(45.0f, carrinho.calcularSubtotal(), 0.001f);
    }

    @Test
    void alterarQuantidadeParaZeroRemoveProduto() {
        Carrinho carrinho = new Carrinho();
        Produto livro = new Produto(1, "Livro", 15.0f);
        carrinho.adicionarProduto(livro, 2);

        carrinho.alterarQuantidade(livro, 0);

        assertTrue(carrinho.estaVazio());
    }

    @Test
    void removerProdutoAtualizaItensImpressos() {
        Carrinho carrinho = new Carrinho();
        Produto livro = new Produto(1, "Livro", 15.0f);
        Produto caneta = new Produto(2, "Caneta", 10.0f);
        carrinho.adicionarProduto(livro, 2);
        carrinho.adicionarProduto(caneta, 1);

        carrinho.removerProduto(caneta);

        assertEquals("Livro - 2\n", carrinho.imprimirCarrinho());
    }

    @Test
    void removerProdutoAusenteLancaExcecao() {
        Carrinho carrinho = new Carrinho();

        assertThrows(IllegalArgumentException.class,
                () -> carrinho.removerProduto(new Produto(3, "Ausente", 5.0f)));
    }

    @Test
    void removerProdutoNuloLancaExcecao() {
        Carrinho carrinho = new Carrinho();

        assertThrows(IllegalArgumentException.class, () -> carrinho.removerProduto(null));
    }

    @Test
    void alterarQuantidadeDeProdutoAusenteLancaExcecao() {
        Carrinho carrinho = new Carrinho();

        assertThrows(IllegalArgumentException.class,
                () -> carrinho.alterarQuantidade(new Produto(3, "Ausente", 5.0f), 2));
    }

    @Test
    void limparEsvaziaCarrinho() {
        Carrinho carrinho = carrinhoComDoisProdutos();

        carrinho.limpar();

        assertTrue(carrinho.estaVazio());
    }

    private Carrinho carrinhoComDoisProdutos() {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionarProduto(new Produto(1, "Livro", 15.0f), 2);
        carrinho.adicionarProduto(new Produto(2, "Caneta", 10.0f), 1);
        return carrinho;
    }
}
