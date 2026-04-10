package Calcula_Agua;


public class AguaCTR {
    
    AguaDAO aguaDAO = new AguaDAO();
    
    public String calcular_agua(AguaDTO aguaDTO)
    {
        return aguaDAO.calcular_agua(aguaDTO);
    }
    
}
