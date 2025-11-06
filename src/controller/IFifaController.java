package controller;

import java.io.IOException;

import model.Lista;
import model.Pilha;

public interface IFifaController {
	public Pilha<String> empilhaBrasileiros(String caminho, String nomes) throws IOException;
	public void desemphilhaBonsBrasileiros(Pilha<String> pilha) throws IOException;
	public Lista<String> listaRevelacoes(String caminho, String nomes) throws IOException;
	public void buscaListaBonsJovens(Lista<String> lista) throws IOException;
}
