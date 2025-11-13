import java.util.Scanner;

public class TestarCarrinho {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Carrinho carrinho = new Carrinho();

        boolean executando = true;

        while (executando) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Adicionar Livro");
            System.out.println("2 - Adicionar DVD");
            System.out.println("3 - Adicionar Servico");
            System.out.println("4 - Exibir Itens do Carrinho");
            System.out.println("5 - Exibir Total da Venda");
            System.out.println("6 - Fim");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine(); // limpar o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do livro: ");
                    String nomeLivro = sc.nextLine();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Código: ");
                    int codigoLivro = sc.nextInt();
                    System.out.print("Preço de custo: ");
                    double precoLivro = sc.nextDouble();

                    Livro livro = new Livro(nomeLivro, autor, isbn, codigoLivro, precoLivro);
                    carrinho.adicionarVendavel(livro);
                    System.out.println("Livro adicionado ao carrinho!");
                    break;

                case 2:
                    System.out.print("Nome do DVD: ");
                    String nomeDvd = sc.nextLine();
                    System.out.print("Gravadora: ");
                    String gravadora = sc.nextLine();
                    System.out.print("Código: ");
                    int codigoDvd = sc.nextInt();
                    System.out.print("Preço de custo: ");
                    double precoDvd = sc.nextDouble();

                    DVD dvd = new DVD(nomeDvd, gravadora, codigoDvd, precoDvd);
                    carrinho.adicionarVendavel(dvd);
                    System.out.println("DVD adicionado ao carrinho!");
                    break;

                case 3:
                    System.out.print("Descrição do serviço: ");
                    String descricao = sc.nextLine();
                    System.out.print("Código: ");
                    int codigoServico = sc.nextInt();
                    System.out.print("Quantidade de horas: ");
                    int horas = sc.nextInt();
                    System.out.print("Valor por hora: ");
                    double valorHora = sc.nextDouble();

                    Servico servico = new Servico(descricao, codigoServico, horas, valorHora);
                    carrinho.adicionarVendavel(servico);
                    System.out.println("Serviço adicionado ao carrinho!");
                    break;

                case 4:
                    System.out.println("\n=== Itens no Carrinho ===");
                    carrinho.exibeItensCarrinho();
                    break;

                case 5:
                    System.out.println("\nTotal de venda: R$ " + carrinho.calculaTotalVenda());
                    break;

                case 6:
                    System.out.println("Encerrando o programa...");
                    executando = false;
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        sc.close();
    }
}
