package crudconsole;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Objeto {

    private String nome;
    private List<String> objetos = new ArrayList<>();

    public String toString() {
        return nome;}

    public void adicionar(Scanner nome) {
        System.out.println("Digite um objeto");
        objetos.add(nome.nextLine());
        System.out.println("Adicionado!");
        System.out.println("=============");
    }

    public void editar(Scanner teclado) {
        listar();
        System.out.println("Digite o número (index) do objeto a ser modificado");
        int n = teclado.nextInt();
        if (n >= 0 && n< objetos.size()) {
            System.out.println("Digite o novo objeto");
            objetos.set(n, teclado.next());
            System.out.println("Objeto alterado com sucesso");
        } else {
            System.out.println("Tente novamente");
        }
        System.out.println("=============");
    }

    public void listar() {
        if(objetos.isEmpty()) {
            System.out.println("A lista está Vazia");
        }
        System.out.println("Lista de objetos: ");
        for (int i = 0; i <objetos.size(); i++) {
            System.out.println(i + " - " + objetos.get(i));
        }
        System.out.println("=============");
    }

    public void excluir() {
        objetos.removeAll(objetos);
        System.out.println("Todos os objetos foram removidos!");
    }

}
