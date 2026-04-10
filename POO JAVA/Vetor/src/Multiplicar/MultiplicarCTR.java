package Multiplicar;


public class MultiplicarCTR {
    
    MultiplicarDAO multiplicarDAO = new MultiplicarDAO();
    
    public String multiplicar(MultiplicarDTO multiplicarDTO)
    {
        return multiplicarDAO.multiplicar(multiplicarDTO);
    }
    
}
