package sistemapedidos;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numeropedido;
    private double valortotal;
    private List<Produto> produtos;

    public Pedido(int numeropedido) {
        this.numeropedido = numeropedido;
        this.produtos = new ArrayList<>();
        this.valortotal = 0.0;
    }

    public int getNumeropedido() {
        return numeropedido;
    }
    public double getValortotal() {
        return valortotal;
    }
    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setNumeropedido(int numeropedido) {
        this.numeropedido = numeropedido;
    }

    public void adicionarProduto(Produto p) {
        if (p != null) {
            produtos.add(p);
            valortotal += p.getPreco();
        }
    }

    public void imprimirPedido () {
        System.out.println("==================================================");
        System.out.println("Pedido nº " + numeropedido);
        System.out.println("Produtos:");
        for (Produto p : produtos) {
            System.out.println(" - " + p.getNome() + " (R$ " + String.format("%.2f", p.getPreco()) + ")");
        }
        System.out.println("Quantidade de itens: " + produtos.size());
        System.out.println("Valor total: R$ " + String.format("%.2f", valortotal));
        System.out.println("========================================\n");

    }
}
