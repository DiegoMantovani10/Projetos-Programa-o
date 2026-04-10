package CNH;

public class MotoristaDAO {
    
    public String verificarIdade(MotoristaDTO motoristaDTO)
            {
                if(motoristaDTO.getIdade() >= 18)
                {
                    return "A pessoa pode ter CNH";
                }
                else
                {
                    return "A pessoa NÃO pode ter CNH";
                }
            }
    
}
