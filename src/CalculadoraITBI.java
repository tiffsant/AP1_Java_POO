import javax.swing.JOptionPane;

public class CalculadoraITBI {
    public static void main(String[] args) {

        String transacao = JOptionPane.showInputDialog("Digite o valor de transação de um imóvel: ");
        String venal = JOptionPane.showInputDialog("Digite o valor venal o imóvel: R$ ");
        String porcITBI = JOptionPane.showInputDialog("Digite o porcentagem do imposto ITBI:");

        double valorTransacao = Double.parseDouble(transacao);
        double valorVenal = Double.parseDouble(venal);
        double valorPorcITBI = Double.parseDouble(porcITBI);

        double calculoBase = Math.max(valorTransacao, valorVenal);

        double imposto = calculoBase * (valorPorcITBI / 100);

        JOptionPane.showMessageDialog(null, "Valor do ITBI: R$ " + String.format("%.2f", imposto));
    }
}