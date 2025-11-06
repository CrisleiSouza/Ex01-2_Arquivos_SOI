package model;

public class Lista<String> {
	private Lista<String> anterior;
	private Lista<String> proximo;
	private String linha;
	
	public Lista(){
		super();
	}
	
	public Lista(String anterior) {
		this.linha = linha;
	}

	public Lista<String> getAnterior() {
		return anterior;
	}
	public void setAnterior(Lista<String> anterior) {
		this.anterior = anterior;
	}
	
	public Lista<String> getProximo() {
		return proximo;
	}
	public void setProximo(Lista<String> proximo) {
		this.proximo = proximo;
	}

	public String getLinha() {
		return linha;
	}
	public void setLinha(String linha) {
		this.linha = linha;
	}
}
