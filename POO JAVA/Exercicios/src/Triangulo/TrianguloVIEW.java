package Triangulo;
import javax.swing.JOptionPane;

public class TrianguloVIEW {
    
    public static void main(String[] args)
    {
        
        try
        {
            TrianguloCTR trianguloCTR = new TrianguloCTR();
            TrianguloDTO trianguloDTO = new TrianguloDTO();
            
            trianguloDTO.setLadoA(Double.parseDouble(JOptionPane.showInputDialog("Informe o Lado A: ")));
            
            trianguloDTO.setLadoB(Double.parseDouble(JOptionPane.showInputDialog("Informe o Lado B: ")));
            
            trianguloDTO.setLadoC(Double.parseDouble(JOptionPane.showInputDialog("Informe o Lado C: ")));
            
            JOptionPane.showMessageDialog(null, trianguloCTR.classificarTriangulo(trianguloDTO));
        }
        
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro no sistema: " + e.getMessage());
        }
    }
    
}
