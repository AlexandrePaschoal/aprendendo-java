package lista;

import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileNotFoundException;
public class Lista02 {

	public static void main(String[] args) {
	ArrayList<Regpro> listaDeProdutos = new ArrayList<>();
	String caminhoArquivo = "C:\\Users\\luisv\\OneDrive\\Área de Trabalho\\ListaPOO.txt";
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
             nome=linha.substring(3,34);
             valors=linha.substring(36,41);
             valor=Double.parseDouble(valors);
             valor = valor /100;
             qtd=Integer.parseInt(linha.substring(43,45));
             cat=Integer.parseInt(linha.substring(46,47));
             listaDeProdutos.add(new Regpro(codigo, nome , valor , qtd, cat));
         }
	         
         leitor.close();
	        } catch (FileNotFoundException e) {
	            System.out.println("Arquivo n o encontrado: " + caminhoArquivo);
	        }
	        // Acesse os objetos na lista
	        for (Regpro produto : listaDeProdutos) {
	            System.out.println(" " + produto.getCodigo() + " " + produto.getDescricao() + " " + produto.getPreco() + " " + produto.getQtd() + " " + produto.getCat());
	            System.out.println();
	        }
	        	Regpro primeiroProduto = listaDeProdutos.get(0);
	        	System.out.println(" " + primeiroProduto.getCodigo() + " " + primeiroProduto.getDescricao() + " " + primeiroProduto.getPreco() + " " + primeiroProduto.getQtd() + " " + primeiroProduto.getCat());
	            System.out.println();
	            //uma maneira de exibir a lista 
	        	int numero = listaDeProdutos.size();
	        	primeiroProduto = listaDeProdutos.get(0);
	        	System.out.println(" " + primeiroProduto.getCodigo() + " " + primeiroProduto.getDescricao() + " " + primeiroProduto.getPreco() + " " + primeiroProduto.getQtd() + " " + primeiroProduto.getCat());
	            System.out.println();
	            primeiroProduto = listaDeProdutos.get(22);
	        	System.out.println(" " + primeiroProduto.getCodigo() + " " + primeiroProduto.getDescricao() + " " + primeiroProduto.getPreco() + " " + primeiroProduto.getQtd() + " " + primeiroProduto.getCat());
	            System.out.println();
	            primeiroProduto = listaDeProdutos.get(numero-1);
	        	System.out.println(" " + primeiroProduto.getCodigo() + " " + primeiroProduto.getDescricao() + " " + primeiroProduto.getPreco() + " " + primeiroProduto.getQtd() + " " + primeiroProduto.getCat());
	            System.out.println();
	            //outra maneira de exibir utilizando o "size" para encontrar a posição do produto
	    }
}
