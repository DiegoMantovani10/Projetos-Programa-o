package Notas;

import javax.swing.JOptionPane;

public class MediaVIEW {

    public static void main(String[] args) {
       
 try{
            MediaDTO mediaDTO = new MediaDTO();
            MediaCTR mediaCTR = new MediaCTR();

            mediaDTO.setN1(Double.parseDouble(JOptionPane.showInputDialog("Informe a nota N1")));
            mediaDTO.setN2(Double.parseDouble(JOptionPane.showInputDialog("Informe a nota N2")));
            mediaDTO.setN3(Double.parseDouble(JOptionPane.showInputDialog("Informe a nota N3")));
            mediaDTO.setN4(Double.parseDouble(JOptionPane.showInputDialog("Informe a nota N4")));

            mediaDTO.setTipo(Integer.parseInt(
                JOptionPane.showInputDialog("Informe a quantidade de notas " +
                "que será utilizado para calcular a média: " +
                "\n1 - para usar as notas N1 e N2" +
                "\n2 - para usar as notas N1, N2 e N3" +        
                "\n3 - para usar as notas N1, N2, N3 e N4")));

            mediaCTR.calcularMedia(mediaDTO);
            
            JOptionPane.showMessageDialog(null, mediaCTR.imprimir());
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null,"Erro no sistema: "+ 
                    e.getMessage());
        }
    }
}