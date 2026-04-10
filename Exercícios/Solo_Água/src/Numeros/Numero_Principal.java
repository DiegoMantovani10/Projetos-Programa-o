package Numeros;
import Numeros.Numero;
import javax.swing.JOptionPane;

public class Numero_Principal {
    public static void main(String[] args)
    {
        Numero numero = new Numero();
        
        JOptionPane.showMessageDialog(null, 
                numero.contagem(
                        Integer.parseInt(JOptionPane.showInputDialog("Informe o início da contagem: ")),
                        Integer.parseInt(JOptionPane.showInputDialog("Informe o final da contagem: "))));
    }
    
}
