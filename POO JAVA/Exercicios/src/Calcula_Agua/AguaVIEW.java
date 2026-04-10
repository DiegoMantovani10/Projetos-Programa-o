package Calcula_Agua;
import javax.swing.JOptionPane;

public class AguaVIEW {
    
    public static void main(String[] args)
    {
        try
        {
            AguaCTR aguaCTR = new AguaCTR();
            AguaDTO aguaDTO = new AguaDTO();
            
            aguaDTO.setAgua(Integer.parseInt(JOptionPane.showInputDialog("Informe a quantidade de água no solo")));
            
            JOptionPane.showMessageDialog(null, aguaCTR.calcular_agua(aguaDTO));
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro no sistema: " + e.getMessage());
        }
    }
    
}
