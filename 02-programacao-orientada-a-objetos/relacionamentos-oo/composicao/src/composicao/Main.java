package composicao;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== COMPOSIÇÃO ===");

        Formulario d = new Formulario("Doadores");

        d.addCampo("Pedro", "A", false, 6);
        d.addCampo("Claudia", "O", true, 8);

        System.out.println(d);
    }
}