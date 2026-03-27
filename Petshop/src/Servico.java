import java.time.LocalDate;

public abstract class Servico {
    protected int codigo;
    protected LocalDate data;
    protected double preco;

    public Servico(int codigo) {
        this.codigo = codigo;
        this.data = LocalDate.now();
    }

    public double getPreco() {
        return preco;
    }

    public abstract String getTipo();
}