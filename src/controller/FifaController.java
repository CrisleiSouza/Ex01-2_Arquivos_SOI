package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import model.Lista;
import model.Pilha;

public class FifaController implements IFifaController {
	
	private Pilha<String> ultimoPilha = null;
	private Lista<String> ultimoLista = null;
	
	public FifaController() {
		super();
	}
	
	@Override
	public Pilha<String> empilhaBrasileiros(String caminho, String nomes) throws IOException {
		File arq = new File(caminho, nomes);
		verificaArquivo(arq);
		
		FileInputStream stream = new FileInputStream(arq);
		InputStreamReader reader = new InputStreamReader(stream);
		BufferedReader buffer = new BufferedReader(reader);
		String linha = buffer.readLine();
		linha = buffer.readLine();
		String[] colunas;
		
		while (linha != null) {
			colunas = linha.split(",");
			
			if (colunas[5].equals("Brazil")) {
				Pilha<String> novoNo = new Pilha<>(linha);
				if (ultimoPilha != null) {
					novoNo.setAnterior(ultimoPilha);
				}
				novoNo.setLinha(linha);
				ultimoPilha = novoNo;
			}

			linha = buffer.readLine();
		}
		
		buffer.close();
		reader.close();
		stream.close();
		return ultimoPilha;
	}

	@Override
	public void desemphilhaBonsBrasileiros(Pilha<String> no) throws IOException {
		String[] linha;
		Pilha<String> anterior;
		
		System.out.println("Brasileiros com Overall acima de 80: ");
		
		while (no != null) {
			linha = no.getLinha().split(",");
			if (Integer.parseInt(linha[7]) > 80) {
				System.out.println(linha[2] + " - " + linha[7]);
			}
			anterior = no.getAnterior();
			no.setAnterior(null);
			no.setLinha(null);
			no = anterior;
		}
	}

	@Override
	public Lista<String> listaRevelacoes(String caminho, String nomes) throws IOException {
		File arq = new File(caminho, nomes);
		verificaArquivo(arq);
		
		FileInputStream stream = new FileInputStream(arq);
		InputStreamReader reader = new InputStreamReader(stream);
		BufferedReader buffer = new BufferedReader(reader);
		String linha = buffer.readLine();
		linha = buffer.readLine();
		String[] colunas;
		
		while(linha != null) {
			colunas = linha.split(",");
			
			if (Integer.parseInt(colunas[3]) <= 20) {
				Lista<String> novoNo = new Lista<>(linha);
				if (ultimoLista != null) {
					novoNo.setAnterior(ultimoLista);
				}
				novoNo.setLinha(linha);
				ultimoLista = novoNo;
			}
			
			linha = buffer.readLine();
		}
		buffer.close();
		reader.close();
		stream.close();
		
		return ultimoLista;
	}

	@Override
	public void buscaListaBonsJovens(Lista<String> no) throws IOException {
		String[] linha;
		Lista<String> anterior;
		
		System.out.println("\nJovens de até 20 anos com Overall acima de 80: ");
		
		while (no != null) {
			linha = no.getLinha().split(",");
			if (Integer.parseInt(linha[7]) > 80) {
				System.out.println(linha[2] + " - Idade: " + linha[3] + " - Overall: " + linha[7]);
			}
			anterior = no.getAnterior();
			no.setAnterior(null);
			no.setLinha(null);
			no = anterior;
		}
	}
	
	private void verificaArquivo(File arq) throws IOException {
		if (!arq.exists() || !arq.isFile()) {
			throw new IOException("Arquivo invalido.");
		}
	}
}