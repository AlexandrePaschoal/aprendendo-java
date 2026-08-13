package professortitulacao;

public class Titulacao {

    private String nome;
    private String grau;

    public Titulacao(String nome, String grau) {
        this.nome = nome;
        this.grau = grau;
    }

    public String getNome() {
        return nome;
    }

    public String getGrau() {
        return grau;
    }

    @Override
    public String toString() {
        return nome + " - " + grau;
    }
}