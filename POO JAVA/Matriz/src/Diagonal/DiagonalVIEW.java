package Diagonal;
import javax.swing.JOptionPane;

public class DiagonalVIEW {

    
    public static void main(String[] args) {
     
      DiagonalDTO diagonalDTO = new DiagonalDTO();
      DiagonalCTR diagonalCTR = new DiagonalCTR();
        
      int num[][] = new int[3][3]; 
      
      for(int linha=0; linha<3; linha++)
        {
            for(int coluna=0; coluna<3; coluna++)
            {
               num[linha][coluna] = Integer.parseInt(JOptionPane.showInputDialog("Informe o número para a posição " + linha + " " + coluna + " da Matriz: "));
               diagonalDTO.setMatriz(num);
            }
        }
      
      diagonalCTR.calcular(diagonalDTO);
      JOptionPane.showMessageDialog(null, diagonalCTR.imprimirMatriz(diagonalDTO));
      JOptionPane.showMessageDialog(null, diagonalCTR.imprimirDiagonal(diagonalDTO));
      
    }
    
}
