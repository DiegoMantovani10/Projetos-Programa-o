
package Salario;

import javax.swing.JOptionPane;

public class SalarioPrincipal {
    public static void main(String[] args) {
        Salario salario = new Salario();
        Double sal, aumento, calculo;
        
        sal = Double.parseDouble(JOptionPane.showInputDialog("Informe seu salário: "));
        aumento = Double.parseDouble(JOptionPane.showInputDialog("Informe o aumento: "));
        calculo = salario.calculoSalario(sal, aumento);
        
        JOptionPane.showMessageDialog(null, "O salário final é " + calculo);
    }
    
}
