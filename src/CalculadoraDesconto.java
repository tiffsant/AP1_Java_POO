import java.util.Scanner;

public class CalculadoraDesconto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("----Valor do Produto---");
        System.out.print("Valor do produto: ");
        double precoProduto = scanner.nextDouble();
        
        System.out.println("----Valor da Procentagem de Desconto----");
        System.out.print("Porcentagem de Desconto: ");
        double porcentagemDesc = scanner.nextDouble();
        
        double valorDesconto = precoProduto * (porcentagemDesc / 100);

        double precoFinal = precoProduto - valorDesconto;

        System.out.println("----Resultados----");
        System.out.println("Valor do desconto: R$ " + String.format("%.2f", valorDesconto));
        System.out.println("Preço final: R$ " + String.format("%.2f", precoFinal));

        scanner.close();
    }
}

