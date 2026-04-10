package Consoante_Vogal;
import javax.swing.JOptionPane;

public class Vogal_Principal {
    
      public static void main(String[] args){
        String letra = "";
        Vogal vogal = new Vogal();
        
        
        do
        {
            letra = JOptionPane.showInputDialog("Informe a letra: ");
            vogal.contagem(letra);
        }while(!letra.equalsIgnoreCase("0"));
        
        JOptionPane.showMessageDialog(null, vogal.mostrar());
    }
    
}
