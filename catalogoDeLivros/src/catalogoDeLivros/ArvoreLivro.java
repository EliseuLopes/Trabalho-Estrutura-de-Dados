
package catalogoDeLivros;

public class ArvoreLivro {
	No raiz; //Entrada

	public ArvoreLivro() {
	raiz = null;
	}

	public void inserir(Livro livro) {
		raiz = inserirNo(raiz, livro);
		}
	//Inserção
	private No inserirNo(No no, Livro livro) {
		if (no == null) {
		return new No(livro);
		}

		        
		if (livro.compareTo(no.livro) < 0) {
		   no.esquerda = inserirNo(no.esquerda, livro); //  menor, vai para esquerda
		} else if (livro.compareTo(no.livro) > 0) {
		   no.direita = inserirNo(no.direita, livro);   //  maior, vai para direita
		} else {
		   System.out.println("Livro já existe na árvore!"); // não insere
		 }

		  return no;
		 }
			// Buscar
		public void buscar(String titulo) {
		  No encontrado = buscarNo(raiz, titulo);
		  if (encontrado != null) {
		    System.out.println("Livro encontrado: " + encontrado.livro);
		  } else {
		    System.out.println("Livro não encontrado.");
		  }
		 }
		
		private No buscarNo(No no, String titulo) {
		 if (no == null) {
		 return null; 
		}
		 int comparacao = titulo.compareToIgnoreCase(no.livro.titulo);
		 if (comparacao == 0) {
		   return no; 
		 }
		 else if (comparacao < 0) {
		   return buscarNo(no.esquerda, titulo);
		 } 
		 else {
		   return buscarNo(no.direita, titulo); 
		 }
		}
		
		//Remover
		public void remover(String titulo) {
		  raiz = removerNo(raiz, titulo);
		}
		private No removerNo(No no, String titulo) {
		  if (no == null) {
		  System.out.println("Livro não encontrado para remover.");
		  return null;
		 }

		 int comparacao = titulo.compareToIgnoreCase(no.livro.titulo);
		 	if (comparacao < 0) {
		 	 no.esquerda = removerNo(no.esquerda, titulo);
		 	} else if (comparacao > 0) {
		     no.direita = removerNo(no.direita, titulo);  
		 	} else {
		      System.out.println("Removendo: " + no.livro);
		      
		      //CAso 1
		      if (no.esquerda == null && no.direita == null) {
		       return null;
		      }
		      
		      //Caso 2
		     if (no.esquerda == null) {
		      return no.direita;
		    }
		     //Caso 3
		     if (no.direita == null) {
		      return no.esquerda;
		     }

		   No sucessor = encontrarMenor(no.direita);
		     no.livro = sucessor.livro; 
		     no.direita = removerNo(no.direita, sucessor.livro.titulo); 
		    }
		 	return no;
		    }
			//Busca menor
		  private No encontrarMenor(No no) {
		    while (no.esquerda != null) {
		     no = no.esquerda;
		    }
		     return no;
		    }
		  //Ordem
		 public void emOrdem() {
		    System.out.println("=== Em-Ordem (ordem alfabética) ===");
		    emOrdemNo(raiz);
		    System.out.println();
		    }

		    private void emOrdemNo(No no) {
		        if (no == null) return;
		        emOrdemNo(no.esquerda);
		        System.out.println(no.livro);
		        emOrdemNo(no.direita);
		    }

		    //Pré Ordem 
		    public void preOrdem() {
		        System.out.println("=== Pré-Ordem ===");
		        preOrdemNo(raiz);
		        System.out.println();
		    }

		    private void preOrdemNo(No no) {
		        if (no == null) return;
		        System.out.println(no.livro);
		        preOrdemNo(no.esquerda);
		        preOrdemNo(no.direita);
		    }

		    //Pós Ordem
		    public void posOrdem() {
		        System.out.println("=== Pós-Ordem ===");
		        posOrdemNo(raiz);
		        System.out.println();
		    }

		    private void posOrdemNo(No no) {
		        if (no == null) return;
		        posOrdemNo(no.esquerda);
		        posOrdemNo(no.direita);
		        System.out.println(no.livro);
		    }
	}

