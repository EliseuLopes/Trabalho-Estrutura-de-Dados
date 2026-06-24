package catalogoDeLivros;

public class Livro {
	String titulo;
	String autor;
	int ano;

	public Livro(String titulo, String autor, int ano) {
	this.titulo = titulo;
	this.autor = autor;
	this.ano = ano;
	}
	//Comparação para ordem alfabetica
	public int compareTo(Livro outro) {
	return this.titulo.compareToIgnoreCase(outro.titulo);
	}
	//Formatação
	public String toString() {
	return "Título: " + titulo + " | Autor: " + autor + " | Ano: " + ano;
	}

}
