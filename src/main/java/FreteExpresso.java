public class FreteExpresso implements FreteStrategy {
    private float valor;

    public FreteExpresso()
    {
        this.valor = 20;
    }

    public FreteExpresso(float valor)
    {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor inválido.");
        }
        this.valor = valor;
    }

    @Override
    public float calcularFrete(float subtotal) {
        return valor;
    }
}
