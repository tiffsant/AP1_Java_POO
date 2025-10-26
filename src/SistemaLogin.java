import java.util.Scanner;

public class SistemaLogin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String loginCorreto = "java8";
        String senhaCorreta = "java8";
        int tentativas = 3;
        
        for (int i = 0; i < tentativas; i++) {
            System.out.println("Username: ");
            String login = scanner.nextLine();
            
            System.out.println("Senha: ");
            String senha = scanner.nextLine();
            
            if (login.equals(loginCorreto) && senha.equals(senhaCorreta)) {
                System.out.println("Acesso permitido!");
                break;
            } else {
                System.out.println("Username ou senha inválidos. Esta é a tentativa " + (i+1) + " de " + tentativas);
                if (i == tentativas - 1) 
                System.out.println("Número máximo de tentativas atingido!");
            }
        }
    }
}
