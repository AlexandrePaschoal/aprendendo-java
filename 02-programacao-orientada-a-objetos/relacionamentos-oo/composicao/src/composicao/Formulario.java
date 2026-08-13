package composicao;

import java.util.ArrayList;
import java.util.List;

public class Formulario {

    private String nome;
    private List<Campo> campos = new ArrayList<>();

    public Formulario(String nome) {
        this.nome = nome;
    }

    public void addCampo(
            String label,
            String tipo,
            boolean obrigatorio,
            int qtdcaracter) {

        campos.add(
                new Campo(label, tipo, obrigatorio, qtdcaracter)
        );

        System.out.println(
                "Novo Campo adicionado ao formulário " + nome
        );
    }

    @Override
    public String toString() {
        return "Formulário de Doação de Sangue "
                + nome
                + " Doador:\n"
                + campos;
    }
}