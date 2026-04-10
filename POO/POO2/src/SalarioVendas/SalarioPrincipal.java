
package SalarioVendas;

import javax.swing.JOptionPane;

public class SalarioPrincipal {
    
    public static void main(String[] args) {
        Salario salario = new Salario();
        Double sal, comissao, vendas, calculo;
        
        sal = Double.parseDouble(JOptionPane.showInputDialog("Informe seu salário: "));
        vendas = Double.parseDouble(JOptionPane.showInputDialog("Informe o valor das vendas: "));
        salario.vendasSalario(sal, vendas);
        
        
        
    }
    
}
