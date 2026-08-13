package agregacao;

import java.util.ArrayList;
import java.util.List;

public class Playlist {

    private String nome;
    private List<Faixa> faixas = new ArrayList<>();

    public Playlist(String nome) {
        this.nome = nome;
    }

    public void adicionar(Faixa f) {
        faixas.add(f);
        System.out.println("Música adicionada a playlist: " + nome);
    }

    public void remover(Faixa f) {
        faixas.remove(f);
        System.out.println("Música removida da playlist: " + nome);
    }

    public List<Faixa> getFaixas(){
        return new ArrayList<>(faixas);
    }

    @Override
    public String toString() {
        return "Playlist " + nome + " está tocando" + faixas;
    }
}
