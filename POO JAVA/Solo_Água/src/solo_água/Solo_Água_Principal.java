package solo_água;
import javax.swing.JOptionPane;

public class Solo_Água_Principal {
    public static void main(String[] args) {
        Solo_Água solo = new Solo_Água();        
        
        JOptionPane.showMessageDialog(null, solo.calcular(
                Integer.parseInt(JOptionPane.showInputDialog(
                        "Digite a quantidade de água no solo: "))));
        
 
    }
    
} 
