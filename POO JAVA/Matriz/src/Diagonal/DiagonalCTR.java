package Diagonal;

public class DiagonalCTR {
    
    DiagonalDAO diagonalDAO = new DiagonalDAO();
    
    public void calcular(DiagonalDTO diagonalDTO) 
    {
    diagonalDAO.calcular(diagonalDTO);
    }
    
    public String imprimirMatriz(DiagonalDTO diagonalDTO)
    {
        return diagonalDAO.imprimirMatriz(diagonalDTO);
    }
    
    public String imprimirDiagonal(DiagonalDTO diagonalDTO)
    {
        return diagonalDAO.imprimirDiagonal(diagonalDTO);
    }
    
}
