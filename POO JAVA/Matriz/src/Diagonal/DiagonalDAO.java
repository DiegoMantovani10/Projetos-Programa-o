package Diagonal;
public class DiagonalDAO {
    
    private String matriz="";
    private String diagonal="";
    
    public void calcular(DiagonalDTO diagonalDTO)
    {
        int n[][] = diagonalDTO.getMatriz();
        
        for(int linha=0; linha<3; linha++)
        {
            for(int coluna=0; coluna<3; coluna++)
            {
               this.matriz += n[linha][coluna] + "   ";
            }
            this.matriz += "\n";
        }
        
        for(int linha=0; linha<3; linha++)
        {
            for(int coluna=0; coluna<3; coluna++)
            {
               if(linha == coluna)
               {
                this.diagonal += n[linha][coluna] + "   ";
               }
               else
               {
                this.diagonal += "   ";
               }
            }
            this.diagonal += "\n";
        }
    }
    
    public String imprimirMatriz(DiagonalDTO diagonalDTO)
    {
        return this.matriz;
    }
    
    public String imprimirDiagonal(DiagonalDTO diagonalDTO)
    {
        return this.diagonal;
    }
    
}
