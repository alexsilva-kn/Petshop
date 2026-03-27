import java.util.ArrayList;
import java.util.List;

public class PetShop {
    private List<Servico> servicos = new ArrayList<>();

    public void adicionar(Servico s) {
        servicos.add(s);
    }

    public double getTotal() {
        double total = 0;
        for (Servico s : servicos) {
            total += s.getPreco();
        }
        return total;
    }

    public void relatorio() {
        for (Servico s : servicos) {
            System.out.println(s.getTipo() + " - R$ " + s.getPreco());
        }
        System.out.println("TOTAL: R$ " + getTotal());
    }
}