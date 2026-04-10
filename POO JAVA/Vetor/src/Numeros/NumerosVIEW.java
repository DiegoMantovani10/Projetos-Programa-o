package Numeros;
import javax.swing.JOptionPane;

public class NumerosVIEW {

    public static void main(String[] args) {
       
        NumerosDTO numerosDTO = new NumerosDTO();
        NumerosCTR numerosCTR = new NumerosCTR();
        int num[] = new int[5];
        
        for(int cont=0; cont<5; cont++)
        {
            num[cont] = Integer.parseInt(JOptionPane.showInputDialog("Informe o número para a posição " + (cont+1)));
            numerosDTO.setN(num);
        }
        
        JOptionPane.showMessageDialog(null, numerosCTR.verificarPosicao(numerosDTO));
        
    }
    
}
