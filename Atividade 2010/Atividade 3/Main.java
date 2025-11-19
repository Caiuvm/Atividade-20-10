public class Main{

public static void main(String[] args) {
 
        Aluno aluno1 = new Aluno("Davi Martins", 22, "Senai2033");
        Aluno aluno2 = new Aluno("Ana Rita", 18, "Senai3200");

        aluno1.exibirDados();
        aluno2.exibirDados();

        aluno1.setIdade(21);

        aluno2.nome = "Davi Martins";
        aluno2.matricula = "Senai3200";

        System.out.println("\nInformações atualizadas:");
        aluno1.exibirDados();
        aluno2.exibirDados();

        System.out.println("\nIdade: " + aluno1.getIdade() + " anos");
    }
}