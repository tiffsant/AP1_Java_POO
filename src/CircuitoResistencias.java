import java.util.Scanner;

public class CircuitoResistencias {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] resistencias = new double[4];
        
        for (int i = 0; i < 4; i++) {
            System.out.print("Digite o valor de quatro resistências " + (i+1) + ": ");
            resistencias[i] = scanner.nextDouble();
        }
        
        double soma = 0;
        double maior = resistencias[0];
        double menor = resistencias[0];
        
        for (double r : resistencias) {
            soma += r;
            if (r > maior) maior = r;
            if (r < menor) menor = r;
        }
        
        System.out.println("Resistências equivalente a: " + soma);
        System.out.println("Maior resistências: " + maior);
        System.out.println("Menor resistências: " + menor);
        
        scanner.close();
    }
}