package Multiplicar;
import javax.swing.JOptionPane;

public class MultiplicarVIEW {


    public static void main(String[] args) {
       
        MultiplicarDTO multiplicarDTO = new MultiplicarDTO();
        MultiplicarCTR multiplicarCTR = new MultiplicarCTR();
        int num1[] = new int[20];
        int num2[] = new int[20];
        
        for(int cont=0; cont<20; cont++)
        {
            num1[cont] = Integer.parseInt(JOptionPane.showInputDialog("Informe o número para a posição " + (cont+1) + " do Vetor 1: "));
            multiplicarDTO.setN1(num1);
        }
        
        for(int cont=0; cont<20; cont++)
        {
            num2[cont] = Integer.parseInt(JOptionPane.showInputDialog("Informe o número para a posição " + (cont+1) + " do Vetor 2: "));
            multiplicarDTO.setN2(num2);
        }
        
        
        JOptionPane.showMessageDialog(null, multiplicarCTR.multiplicar(multiplicarDTO));
        
    }
    
}
