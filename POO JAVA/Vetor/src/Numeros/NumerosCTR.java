package Numeros;


public class NumerosCTR {
    
    NumerosDAO numerosDAO = new NumerosDAO();
    
    public String verificarPosicao(NumerosDTO numerosDTO)
    {
        return numerosDAO.verificarPosicao(numerosDTO);
    }
    
}
