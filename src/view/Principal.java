package view;

import controller.FifaController;
import model.Pilha;
import model.Lista;

public class Principal {

	public static void main(String[] args) {
		try {
			FifaController controle = new FifaController();
			Pilha<String> pilha = controle.empilhaBrasileiros("c:\\TEMP", "data.csv");
			controle.desemphilhaBonsBrasileiros(pilha);
			Lista<String> lista = controle.listaRevelacoes("c:\\TEMP", "data.csv");
			controle.buscaListaBonsJovens(lista);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
}
