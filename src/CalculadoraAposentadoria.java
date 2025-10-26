import java.util.Scanner;

public class CalculadoraAposentadoria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();
        
        System.out.print("Digite o sexo (M ou F): ");
        String sexo = scanner.next();
        
        System.out.print("Digite os anos de contribuição: ");
        int anosContrib = scanner.nextInt();
        
        int idadeMin = sexo.equalsIgnoreCase("M") ? 65 : 62;
        int contribMin = sexo.equalsIgnoreCase("F") ? 35 : 30;
        
        if (idade >= idadeMin || anosContrib >= contribMin) {
            System.out.println("Já pode se aposentar!");
        } else {
            int faltamIdade = idadeMin - idade;
            int faltamContrib = contribMin - anosContrib;
            int faltam = Math.min(Math.max(faltamIdade, 0), Math.max(faltamContrib, 0));
            System.out.println("Faltam " + faltam + " anos para se aposentar!");
        } 
        
        scanner.close();
    }
}