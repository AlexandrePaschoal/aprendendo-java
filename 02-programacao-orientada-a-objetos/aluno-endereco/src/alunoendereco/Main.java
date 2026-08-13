package alunoendereco;

public class Main {

    public static void main(String[] args) {

        Aluno aluno = new Aluno ("Pedro", "Rua A", "Recife");

        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("Endereço: " + aluno.getEndereco());

    }

}
