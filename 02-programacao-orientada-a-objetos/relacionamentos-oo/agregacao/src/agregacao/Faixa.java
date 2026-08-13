package agregacao;

public class Faixa {

    private String musica;
    private String artista;
    private int tempo;

    public Faixa(String musica, String artista, int tempo) {
        this.musica = musica;
        this.artista = artista;
        this.tempo = tempo;
    }
    public String getMusica() {
        return musica;
    }
    public String getArtista() {
        return artista;
    }

    @Override
    public String toString() {
        return musica + " - " + artista + ": " + tempo + " min";
    }

}
