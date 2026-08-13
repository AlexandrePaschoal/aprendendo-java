package composicao;

public class Campo {

    private String label;
    private String tipo;
    private boolean obrigatorio;
    private int qtdcaracter;

    public Campo(String label, String tipo, boolean obrigatorio, int qtdcaracter) {
        this.label = label;
        this.tipo = tipo;
        this.obrigatorio = obrigatorio;
        this.qtdcaracter = qtdcaracter;
    }

    @Override
    public String toString() {
        return "Campo{" +
                "label='" + label + '\'' +
                ", tipo='" + tipo + '\'' +
                ", obrigatorio=" + obrigatorio +
                ", qtdcaracter=" + qtdcaracter +
                '}';
    }
}