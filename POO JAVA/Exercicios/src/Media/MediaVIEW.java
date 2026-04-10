package Media;
import javax.swing.JOptionPane;

public class MediaVIEW {
    
    public static void main(String[] args)
    {
        try
        {
            MediaCTR mediaCTR = new MediaCTR();
            MediaDTO mediaDTO = new MediaDTO();
            
            mediaDTO.setNota1(Double.parseDouble(JOptionPane.showInputDialog("Digite a nota 1: ")));
            mediaDTO.setNota2(Double.parseDouble(JOptionPane.showInputDialog("Digite a nota 2: ")));
            
            JOptionPane.showMessageDialog(null, mediaCTR.calcular_media(mediaDTO));
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro no sistema: " + e.getMessage());
        }
    }
    
}
