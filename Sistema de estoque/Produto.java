public class Produto {

    
    String nome;
    double precoUnitario;
    int quantidadeEmEstoque;

    
    public void exibirInformacoes() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço unitário: R$ %.2f%n", precoUnitario);
        System.out.println("Quantidade atual: " + quantidadeEmEstoque);
    }

    
    public void adicionarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: a quantidade a adicionar deve ser maior que zero.");
        } else {
            quantidadeEmEstoque += quantidade;
            System.out.println("Foram adicionadas " + quantidade + " unidades de " + nome + ".");
        }
    }

    
    public void retirarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: a quantidade a retirar deve ser maior que zero.");
        } else if (quantidade > quantidadeEmEstoque) {
            System.out.println("Erro: quantidade insuficiente em estoque. Disponível: " + quantidadeEmEstoque);
        } else {
            quantidadeEmEstoque -= quantidade;
            System.out.println("Foram retiradas " + quantidade + " unidades de " + nome + ".");
        }
    }

    
    public double calcularValorTotalEstoque() {
        return precoUnitario * quantidadeEmEstoque;
    }

    
    public double simularDesconto(double percentual) {
        return precoUnitario - (precoUnitario * percentual / 100.0);
    }
}