package alunoendereco;

public class Endereco {
    private String rua;
    private String cidade;

    public Endereco(String rua, String cidade) {
        this.rua = rua;
        this.cidade = cidade;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    @Override //Utilizado para "priorizar" o método, transforma ele no principal...

    public String toString() {
        return rua + ", " + cidade;
    }
}