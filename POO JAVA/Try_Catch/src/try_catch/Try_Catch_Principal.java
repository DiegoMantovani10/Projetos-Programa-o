package try_catch;

import javax.swing.JOptionPane;

public class Try_Catch_Principal {

    public static void main(String[] args) {
       try
       {
           Try_Catch try_catch = new Try_Catch();
           JOptionPane.showMessageDialog(null,
                   try_catch.calcular(
                   Integer.parseInt(
                   JOptionPane.showInputDialog("Infore o número")
                   )
                   ));
       }
       catch(Exception e)
       {
           JOptionPane.showMessageDialog(null,"Erro 001");
           System.out.println("Erro001 - Digite um número" + e.getMessage());
       }
       finally
       {
           JOptionPane.showMessageDialog(null, "Fim do Sistema");
       }
        
    }
    
}
