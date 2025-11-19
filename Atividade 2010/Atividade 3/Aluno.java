public class Aluno {

    public String nome;
    private int idade;
    protected String matricula;

    public Aluno(String nome, int idade, String matricula) {
        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        validarIdade();// Nao funciona por isso tem que ter o ger/set na idade
    }

    public void exibirDados() {
        System.out.println("\nNome: " + nome);
        System.out.println("Matrícula: " + matricula);
    }

    private void validarIdade() {
        if (idade > 0) {
            System.out.println("Idade válida: " + idade + " anos");
        } else {
            System.out.println("Idade inválida!");
        }
    }
    
    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade > 0) {
            this.idade = idade;
            System.out.println("Idade atualizada para: " + idade);
        } else {
            System.out.println("Idade inválida!");
        }
    }
}