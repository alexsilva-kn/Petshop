public class Banho extends Servico {
    private Tamanho tamanho;
    private Pelo pelo;

    public Banho(int codigo, Tamanho tamanho, Pelo pelo) {
        super(codigo);
        this.tamanho = tamanho;
        this.pelo = pelo;
        calcularPreco();
    }

    private void calcularPreco() {
        double base = 0;

        if (tamanho == Tamanho.PEQUENO) base = 50;
        else if (tamanho == Tamanho.MEDIO) base = 60;
        else base = 70;

        if (pelo == Pelo.MEDIO) base += 15;
        else if (pelo == Pelo.LONGO) base += 25;

        this.preco = base;
    }

    public String getTipo() {
        return "Banho";
    }
}