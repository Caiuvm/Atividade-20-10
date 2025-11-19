public class Main{

    public static void main(String[] args) {
        Livro livro1 = new Livro("Drácula", "Bram Stoker", 192);
        Livro livro2 = new Livro("O pequeno Principe", "Antoine de Saint-Exupéry", 96);

        System.out.println("Livro 1: " + livro1.titulo + " - " + livro1.paginas + " páginas");
        System.out.println("Livro 2: " + livro2.titulo + " - " + livro2.paginas + " páginas");

        System.out.println("\nAutor do livro 1: " + livro1.getAutor());
        System.out.println("Autor do livro 2: " + livro2.getAutor());

        System.out.println();
        livro1.exibirInfo();
        livro2.exibirInfo();
    }
}