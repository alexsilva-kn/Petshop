public class Tosa extends Servico {
    private Tamanho tamanho;

    public Tosa(int codigo, Tamanho tamanho) {
        super(codigo);
        this.tamanho = tamanho;
        calcularPreco();
    }

    private void calcularPreco() {
        if (tamanho == Tamanho.PEQUENO) preco = 30;
        else if (tamanho == Tamanho.MEDIO) preco = 40;
        else preco = 50;
    }

    public String getTipo() {
        return "Tosa";
    }
}