package Altura_Peso;

import javax.swing.JOptionPane;

public class AlturaVIEW {

   
    public static void main(String[] args) {
       
        
        try
        {
            AlturaCTR alturaCTR = new AlturaCTR();
            AlturaDTO alturaDTO = new AlturaDTO();
            
            alturaDTO.setAltura(Float.parseFloat(JOptionPane.showInputDialog("Digite a altura: ")));
            alturaDTO.setPeso(Float.parseFloat(JOptionPane.showInputDialog("Digite o peso: ")));
            
            JOptionPane.showMessageDialog(null, alturaCTR.altura_peso(alturaDTO));
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro no sistema: " + e.getMessage());
        }
        
    }
    
}
