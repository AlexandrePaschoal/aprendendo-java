package associacao;

public class Fotografo {

    private String nome;

    public Fotografo (String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void cobrirEvento(Evento evento) {
        System.out.println(getNome() + " está cobrindo o evento: " + evento.getNome() );
    }
}
