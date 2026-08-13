package alunoendereco;

public class Aluno {
    private String nome;
    private Endereco endereco;

    public Aluno(String nome, String rua, String cidade) {
        this.nome = nome;
        this.endereco = new Endereco(rua,cidade);
    }
    public String getNome() {
        return nome;
    }
    public Endereco getEndereco() {
        return endereco;
    }
}