import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ===== CADASTRO DE PRODUTOS =====
        System.out.println("===== CADASTRO DE PRODUTOS =====");

        Produto produto1 = new Produto();
        System.out.print("Produto 1 - Nome: ");
        produto1.nome = scanner.nextLine();
        System.out.print("Produto 1 - Preço: ");
        produto1.precoUnitario = scanner.nextDouble();
        System.out.print("Produto 1 - Quantidade inicial: ");
        produto1.quantidadeEmEstoque = scanner.nextInt();
        scanner.nextLine(); 

        Produto produto2 = new Produto();
        System.out.print("Produto 2 - Nome: ");
        produto2.nome = scanner.nextLine();
        System.out.print("Produto 2 - Preço: ");
        produto2.precoUnitario = scanner.nextDouble();
        System.out.print("Produto 2 - Quantidade inicial: ");
        produto2.quantidadeEmEstoque = scanner.nextInt();

        
        System.out.println("\n===== MOVIMENTAÇÃO DO ESTOQUE =====");
        System.out.print("Quantidade para adicionar ao " + produto1.nome + ": ");
        int qtdAdicionar = scanner.nextInt();
        produto1.adicionarEstoque(qtdAdicionar);

        System.out.print("Quantidade para retirar do " + produto2.nome + ": ");
        int qtdRetirar = scanner.nextInt();
        produto2.retirarEstoque(qtdRetirar);

        
        System.out.println("\n===== SIMULAÇÃO DE DESCONTO =====");
        System.out.print("Percentual de desconto para " + produto1.nome + ": ");
        double percentual = scanner.nextDouble();
        double precoComDesconto = produto1.simularDesconto(percentual);

        
        System.out.println("\n===== RESULTADO FINAL =====");

        // Produto 1
        produto1.exibirInformacoes();
        System.out.printf("Valor total em estoque: R$ %.2f%n", produto1.calcularValorTotalEstoque());
        System.out.printf("Preço com desconto: R$ %.2f%n", precoComDesconto);

        // Produto 2
        produto2.exibirInformacoes();
        System.out.printf("Valor total em estoque: R$ %.2f%n", produto2.calcularValorTotalEstoque());

        scanner.close();
    }
}