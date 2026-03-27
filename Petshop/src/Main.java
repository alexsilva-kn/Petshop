public class Main {
    public static void main(String[] args) {

        PetShop ps = new PetShop();

        ps.adicionar(new Banho(1, Tamanho.PEQUENO, Pelo.LONGO));
        ps.adicionar(new Hotelzinho(2, Tamanho.MEDIO, 5));
        ps.adicionar(new Tosa(3, Tamanho.GRANDE));

        ps.relatorio();
    }
}