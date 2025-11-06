package model;

public class Pilha<String> {
	private Pilha<String> anterior;
	private String linha;
	
	public Pilha(){
		super();
	}
	
	public Pilha(String anterior) {
		this.linha = linha;
		this.anterior = null;
	}

	public Pilha<String> getAnterior() {
		return anterior;
	}
	public void setAnterior(Pilha<String> anterior) {
		this.anterior = anterior;
	}

	public String getLinha() {
		return linha;
	}
	public void setLinha(String linha) {
		this.linha = linha;
	}
}
