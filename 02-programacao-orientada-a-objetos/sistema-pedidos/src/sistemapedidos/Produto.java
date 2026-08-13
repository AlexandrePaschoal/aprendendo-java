package sistemapedidos;

public class Produto {

    //atributos
    private int codigo;
    private String nome;
    private double preco;
    private int qtd_est;
    //construtor
    public Produto(int codigo, String nome, double preco, int qtd_est) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.qtd_est = qtd_est;
    }
    //GETs
    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQtd_est() {
        return qtd_est;
    }

    // SETs
    public void setCodigo(int codigo) {
        this.codigo = codigo; }
    public void setNome(String nome) {
        this.nome = nome; }
    public void setPreco(double preco) {
        this.preco = preco; }
    public void setQtd_est(int qtd_est) {
        this.qtd_est = qtd_est; }

    @Override
    public String toString() {
        return String.format("Código: %d | Nome: %s | Preço: R$ %.2f | Estoque: %d",
                codigo, nome, preco, qtd_est);
    }

}
