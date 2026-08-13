package calculoidade;

public class Main {

    public static void main(String[] args) {

        Professor professor = new Professor(
                "Adilson",
                "123.456.789-00",
                1980
        );

        int idade = professor.idade(2025);

        System.out.println("Professor: " + professor.getNome());
        System.out.println("CPF: " + professor.getCpf());
        System.out.println("Idade: " + idade + " anos");
    }
}