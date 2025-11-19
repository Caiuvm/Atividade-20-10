public class Main{

    public static void main(String[] args) {

        Produto p1 = new Produto("Camisa Lacoste", 149.90, 16);
 
        p1.exibirInfo();

        System.out.println("\nPreço: R$ " + p1.getPreco());

        System.out.println("\nSimulando a venda:");
        p1.venderProduto(3);
        p1.venderProduto(15);

        p1.nome = "Camisa Lacoste Regata ";
        p1.quantidade = 5;

        p1.setPreco(79.90);

        System.out.println("\nInformações atualizadas:");
        p1.exibirInfo();
    }
}
