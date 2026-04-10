
package introducão;

import javax.swing.JOptionPane;

public class Cliente {
    public static void main(String[] args) {
        String nome, cpf;
        
        nome = JOptionPane.showInputDialog("Informe o Nome:");
        cpf = JOptionPane.showInputDialog("Informe seu CPF:");
        
        JOptionPane.showMessageDialog(null, nome + "    " + cpf);
    }
}
