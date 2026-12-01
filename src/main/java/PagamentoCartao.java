public class PagamentoCartao implements Pagamento{
    private String numeroCartao;

    public PagamentoCartao(String numeroCartao){
        this.numeroCartao = numeroCartao;
    }

    @Override
    public boolean pagar(float valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido.");
        }
        if(numeroCartao == null || numeroCartao.length() != 16){
            throw new IllegalArgumentException("Número do cartão inválido");
        }
        return true;
    }
}
