package agregacao;

public class Main {

    public static void main (String[] args){

        System.out.println("\n=== AGREGAÇÃO ===");
        Playlist rock = new Playlist("Rock");
        Faixa f1 = new Faixa("Start Me Up","The Rolling Stones",4);
        Faixa f2 = new Faixa("One","Metallica",6);
        rock.adicionar(f1);
        rock.adicionar(f2);
        System.out.println("Playlist atual: "+ rock.getFaixas());
        rock.remover(f2);
        System.out.println("Playlist alualizada após remoção: "+ rock.getFaixas());
        System.out.println("Playlist tocando: "+ f1);

    }
}
