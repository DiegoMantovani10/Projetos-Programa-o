package matriz;

public class MatrizDAO {
   
    private String resposta="";
    
    public String mostrarMatriz(MatrizDTO matrizDTO)
    {
        int n[][] = matrizDTO.getMatriz();
        for(int linha=0; linha<2; linha++)
        {
            for(int coluna=0; coluna<3; coluna++)
            {
               this.resposta += n[linha][coluna] + "   ";
            }
            this.resposta += "\n";
        }
        return this.resposta;
    }
    
}
