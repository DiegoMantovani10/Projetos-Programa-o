package CNH;


public class MotoristaCTR {
    
     MotoristaDAO motoristaDAO = new MotoristaDAO();
    
    public String verificarIdade(MotoristaDTO motoristaDTO)
    {
        return motoristaDAO.verificarIdade(motoristaDTO);
    }
    
}
