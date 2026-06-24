package catalogoDeLivros;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArvoreLivro	 arvore = new ArvoreLivro ();
        Scanner sc = new Scanner(System.in);

        arvore.inserir(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        arvore.inserir(new Livro("A Moreninha", "Joaquim Manoel de Macedo", 1844));
        arvore.inserir(new Livro("Vidas Secas", "Graciliano Ramos", 1938));
        arvore.inserir(new Livro("O Cortiço", "Aluísio Azevedo", 1890));


        System.out.println("=== Catálogo de Livros - Árvore Binária de Busca ===");
        System.out.println("4 livros carregados com sucesso!\n");

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("------ MENU ------");
            System.out.println("1 - Inserir livro");
            System.out.println("2 - Buscar por título");
            System.out.println("3 - Remover livro");
            System.out.println("4 - Exibir em-ordem");
            System.out.println("5 - Exibir pré-ordem");
            System.out.println("6 - Exibir pós-ordem");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();
                    arvore.inserir(new Livro(titulo, autor, ano));
                    System.out.println("Livro inserido!\n");
                    break;

                case 2:
                    System.out.print("Digite o título para buscar: ");
                    String busca = sc.nextLine();
                    arvore.buscar(busca);
                    System.out.println();
                    break;

                case 3:
                    System.out.print("Digite o título para remover: ");
                    String remover = sc.nextLine();
                    arvore.remover(remover);
                    System.out.println();
                    break;

                case 4:
                    arvore.emOrdem();
                    break;

                case 5:
                    arvore.preOrdem();
                    break;

                case 6:
                    arvore.posOrdem();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!\n");
            }
        }

        sc.close();
    }
}