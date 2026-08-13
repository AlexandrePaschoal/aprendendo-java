package calculoidade;

public class Professor {

    private String nome;
    private String cpf;
    private int anoNascimento;

    public Professor(String nome, String cpf, int anoNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.anoNascimento = anoNascimento;
    }

    public int idade(int anoAtual) {
        return anoAtual - anoNascimento;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }
}