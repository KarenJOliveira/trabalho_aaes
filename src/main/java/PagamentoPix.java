public class PagamentoPix implements Pagamento{
    private String chave;

    public PagamentoPix() {
    }

    public PagamentoPix(String chave) {
        this.chave = chave;
    }

    @Override
    public boolean pagar(float valor) {
        if(valor <= 0)
        {
            throw new IllegalArgumentException("Valor inválido.");
        }

        if (chave == null || chave.length() != 32)
        {
            throw new IllegalArgumentException("Chave pix inválida");
        }

        return true;
    }
}
