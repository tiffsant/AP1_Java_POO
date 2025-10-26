import javax.swing.JOptionPane;

public class SistemaAvaliacao {
    public static void main(String[] args) {

        String nota1 = JOptionPane.showInputDialog("Digite a nota da prova 1: ");
        String nota2 = JOptionPane.showInputDialog("Digita a nota da prova 2: ");
        String trabalho = JOptionPane.showInputDialog("Digite a nota do trabalho: ");

        double notaProva1 = Double.parseDouble(nota1);
        double notaProva2 = Double.parseDouble(nota2);
        double notaTrabalho = Double.parseDouble(trabalho);

        double media = (notaProva1 + notaProva2 + notaTrabalho) / 3;

        String resultado;
        if (media >= 6) {
            resultado = "Aluno aprovado!";
        } else {
            resultado = "Aluno reprovado!";
        }

        JOptionPane.showMessageDialog(null, "Média: " + String.format("%.2f", media) + "\nSituação: " + resultado);
    }
}
