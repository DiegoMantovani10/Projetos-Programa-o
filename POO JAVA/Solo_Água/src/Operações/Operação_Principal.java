package Operações;
import javax.swing.JOptionPane;

public class Operação_Principal {
    public static void main(String[] args) {
        Operação operação = new Operação();
        
        int opc, n1, n2;
        
        opc = Integer.parseInt(JOptionPane.showInputDialog("Informe a operação 1 - Soma e 2 - Subtração: "));
        n1 = Integer.parseInt(JOptionPane.showInputDialog("Informe o número 1: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Informe o número 2: "));
        
        JOptionPane.showMessageDialog(null, operação.calcular(opc, n1, n2));
    }
    
}
