package professortitulacao;

public class Main {

    public static void main(String[] args) {

        Titulacao titulacao = new Titulacao(
                "Mestrado em Computação",
                "Mestre"
        );

        Professor professor = new Professor(
                "Carlos",
                titulacao
        );

        System.out.println("Professor: " + professor.getNome());
        System.out.println("Titulação: " + professor.getTitulacao());
    }
}