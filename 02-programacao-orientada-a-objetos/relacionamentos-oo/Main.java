package projeto;

import model.agregacao.Faixa;
import model.agregacao.Playlist;
import model.associacao.Evento;
import model.associacao.Fotografo;
import model.composicao.Formulario;

public class Main {
	public static void main(String[] args) {
		System.out.println("=== ASSOCIAÇÃO ===");
		Evento casamento = new Evento("Casamento");
		Fotografo paulo = new Fotografo("Paulo");
		paulo.cobrirEvento(casamento);
		System.out.println("\n=== AGREGAÇÃO ===");
		Playlist metal = new Playlist("Metal");
		Faixa f1 = new Faixa("Blind","Korn",4);
		Faixa f2 = new Faixa("Clenched Fist","Sepultura",6);
		metal.adicionar(f1);
		metal.adicionar(f2);
		System.out.println("Playlist atual:"+ metal.getFaixas());
		metal.remover(f2);
		System.out.println("Playlist alualizada após remoção:"+ metal.getFaixas());
		System.out.println("Playlist tocando:"+ f1);
		System.out.println("\n=== COMPOSIÇÃO ===");
		Formulario d = new Formulario("Doadores");
		d.addCampo("Pedro", "A", false,6);
		d.addCampo("Claudia", "O", true,8);
		System.out.println(d);
		}
	}
