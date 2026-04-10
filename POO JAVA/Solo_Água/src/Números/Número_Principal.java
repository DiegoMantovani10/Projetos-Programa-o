package Números;
import javax.swing.JOptionPane;

public class Número_Principal {
    public static void main(String[] args)
    {
        Número numero = new Número();
        
        JOptionPane.showMessageDialog(null, 
                numero.contagem(
                        Integer.parseInt(JOptionPane.showInputDialog("Informe o início da contagem: "))));
                        Integer.parseInt(JOptionPane.showInputDialog("Informe o final da contagem: "));
    }
    
}
