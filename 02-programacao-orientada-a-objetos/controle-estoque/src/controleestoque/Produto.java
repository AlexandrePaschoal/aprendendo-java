package controleestoque;

public class Produto {

    //atributos
    private int codigo;
    private String nome;
    private int qtd;

    //construtor
    public Produto(int codigo, String nome, int qtd) {
        this.codigo = codigo;
        this.nome = nome;
        this.qtd = qtd;
    }
    //metodos
    public void adicionar(int qtdad) {
        this.qtd=this.qtd + qtdad;
    }
    public void retirar(int qtdrt) {
        this.qtd=this.qtd - qtdrt;
    }

    //Programa principal
    public static void main(String[] args) {
        Produto p1 = new Produto(001,"Maçã", 89);
        p1.adicionar(30);
        p1.retirar(20);
        System.out.println("Código: " + p1.codigo);
        System.out.println("Produto: " + p1.nome);
        System.out.println("Quantidade em estoque: " + p1.qtd);

    }

}
