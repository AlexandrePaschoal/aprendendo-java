package projeto;

import banco.Conta;
import cadastro.Pessoa;

public class Projeto {

    public static void main(String[] args) {
        Pessoa novaPessoa = new Pessoa("Joao", 25, 100, 123456789);
        System.out.println(novaPessoa.getNome());

        novaPessoa.setNome("Marcos");
        Conta conta1 = new Conta(novaPessoa, 1234, 125480);
        System.out.println(conta1.getTitular());
        System.out.println(conta1.getAgencia());
        System.out.println(conta1.getNumeroConta());
    }

}