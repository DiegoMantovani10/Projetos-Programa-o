package Do_While;
import javax.swing.JOptionPane;

public class Numero_principal {
    
    
    public static void main(String[] args){
        int num=1;
        Numero numero = new Numero();
        
        do
        {
       num = Integer.parseInt(
       JOptionPane.showInputDialog("Informe o número"));
       numero.somar(num);
        }
        while(num!=0);
        
        JOptionPane.showMessageDialog(null, numero.mostra());
    }
}
