package sistemapedidos;

public class Projeto {

    public static void main(String[] args) {
        // Criação de 3 produtos
        Produto p1 = new Produto(01, "Teclado Mecânico", 199.90, 15);
        Produto p2 = new Produto(02, "Mouse Óptico", 79.90, 30);
        Produto p3 = new Produto(03, "Headset Gamer", 249.90, 10);

        // Pedido 1: agrega 2 produtos (p1, p2)
        Pedido pedido1 = new Pedido(001);
        pedido1.adicionarProduto(p1);
        pedido1.adicionarProduto(p2);

        // Pedido 2: agrega 3 produtos (p1, p2, p3)
        Pedido pedido2 = new Pedido(002);
        pedido2.adicionarProduto(p1);
        pedido2.adicionarProduto(p2);
        pedido2.adicionarProduto(p3);

        // Impressão dos dados
        pedido1.imprimirPedido();
        pedido2.imprimirPedido();
    }

}

