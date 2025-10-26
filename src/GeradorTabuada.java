import java.util.Scanner;

public class GeradorTabuada {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Escolha um número para ver a tabuada (1 a 10): ");
        int num = scanner.nextInt();
        
        System.out.println("\nA tabuada escolhida foi: " + num + "\n");
        System.out.println("\nResultado da escolha!");
        for (int i = 1; i <= 10; i++) {
            int resultado = num * i;
            System.out.println(num + " x " + i + " = " + resultado);
        }
        
        scanner.close();
    }
}