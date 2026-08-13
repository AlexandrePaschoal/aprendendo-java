package lista;

import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class ListaDeProdutos {

    public static void main(String[] args) {
        ArrayList<Regpro> listaDeProdutos = new ArrayList<>();
        String caminhoArquivo = "aprendendo-java/04-manipulacao-de-arquivos/lista-produtos/dados/ListaPOO.txt";
        int codigo=0;
        String nome;
        String valors;
        double valor=0;
        int qtd = 0;
        int cat =0;
        try {
            // Crie um objeto File para representar o arquivo
            File arquivo = new File(caminhoArquivo);
            // Crie um objeto Scanner para ler o conte do do arquivo
            Scanner leitor = new Scanner(arquivo);
            // Use um loop para ler e imprimir cada linha do arquivo
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                codigo = Integer.parseInt(linha.substring(0,2));
                nome=linha.substring(3,35);
                valors=linha.substring(35,40);
                valor=Double.parseDouble(valors);
                valor = valor /100;
                qtd=Integer.parseInt(linha.substring(42,44));
                cat=Integer.parseInt(linha.substring(45,46));
                listaDeProdutos.add(new Regpro(codigo, nome , valor , qtd, cat));
            }
            leitor.close();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado: " + caminhoArquivo);
        }
        // Acesse os objetos na lista
        for (Regpro produto : listaDeProdutos) {
            System.out.println(" " + produto.getCodigo() + " " + produto.getDescricao() + " " + produto.getPreco() + " " + produto.getQtd() + " " + produto.getCat());
            System.out.println();
        }
    }

    public static void add(Regpro regpro) {
    }
}
