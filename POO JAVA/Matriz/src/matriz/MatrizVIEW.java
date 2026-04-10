package matriz;
import javax.swing.JOptionPane;

public class MatrizVIEW {

    public static void main(String[] args) {
     
      MatrizDTO matrizDTO = new MatrizDTO();
      MatrizCTR matrizCTR = new MatrizCTR();
        
      int num[][] = new int[2][3]; 
        
      for(int linha=0; linha<2; linha++)
        {
            for(int coluna=0; coluna<3; coluna++)
            {
            num[linha][coluna] = Integer.parseInt(JOptionPane.showInputDialog("Informe o número para a posição " + linha + " " + coluna + " da Matriz: "));
            matrizDTO.setMatriz(num);
            }
        }
      
      JOptionPane.showMessageDialog(null, matrizCTR.mostrarMatriz(matrizDTO));
        
    }
    
}
