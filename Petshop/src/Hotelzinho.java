public class Hotelzinho extends Servico {
    private Tamanho tamanho;
    private int horas;

    public Hotelzinho(int codigo, Tamanho tamanho, int horas) {
        super(codigo);
        this.tamanho = tamanho;
        this.horas = horas;
        calcularPreco();
    }

    private void calcularPreco() {
        double valorHora = 0;

        if (tamanho == Tamanho.PEQUENO) valorHora = 12;
        else if (tamanho == Tamanho.MEDIO) valorHora = 18;
        else valorHora = 25;

        this.preco = valorHora * horas;
    }

    public String getTipo() {
        return "Hotelzinho";
    }
}