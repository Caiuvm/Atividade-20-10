public class Produto {

    public String nome;
    private double preco;
    protected int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("O preço não pode ser negativo!");
        }
    }

    public void venderProduto(int unidades) {
        if (unidades > quantidade) {
            System.out.println("Erro: estoque insuficiente! (" + quantidade + " disponíveis)");
        } else if (unidades <= 0) {
            System.out.println("A quantidade vendida deve ser maior que zero!");
        } else {
            quantidade -= unidades;
            System.out.println("Venda realizada: " + unidades + " unidades vendidas.");
            System.out.println("Estoque restante: " + quantidade);
        }
    }

    public void exibirInfo() {
        System.out.println("\nProduto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
    }
}