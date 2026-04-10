package Inverso;
import javax.swing.JOptionPane;

public class InversoVIEW {

    public static void main(String[] args) {
        
        InversoDTO inversoDTO = new InversoDTO();
        InversoCTR inversoCTR = new InversoCTR();
        int num[] = new int[20];
        
        for(int cont=0; cont<20; cont++)
        {
            num[cont] = Integer.parseInt(JOptionPane.showInputDialog("Informe o número para a posição " + (cont+1)));
            inversoDTO.setN(num);
        }
        
        JOptionPane.showMessageDialog(null, inversoCTR.posicaoInversa(inversoDTO));
        
    }
    
}
