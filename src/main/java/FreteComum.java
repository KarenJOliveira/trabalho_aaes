public class FreteComum implements FreteStrategy{
    private float valor;

    public FreteComum()
    {
        this.valor = 10;
    }

    public FreteComum(float valor)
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
