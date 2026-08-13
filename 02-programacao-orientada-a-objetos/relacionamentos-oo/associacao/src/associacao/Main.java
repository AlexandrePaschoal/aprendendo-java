package associacao;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ASSOCIAÇÃO ===");
        Evento casamento = new Evento("Casamento");
        Fotografo paulo = new Fotografo("Paulo");
        paulo.cobrirEvento(casamento);

    }
}
