package professortitulacao;

public class Professor {

    private String nome;
    private Titulacao titulacao;

    public Professor(String nome, Titulacao titulacao) {
        this.nome = nome;
        this.titulacao = titulacao;
    }

    public String getNome() {
        return nome;
    }

    public Titulacao getTitulacao() {
        return titulacao;
    }
}