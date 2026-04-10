package Inverso;


public class InversoCTR {
   
    InversoDAO inversoDAO = new InversoDAO();
    
    public String posicaoInversa(InversoDTO inversoDTO)
    {
        return inversoDAO.posicaoInversa(inversoDTO);
    }
    
}
