package Altura_Peso;


public class AlturaCTR {
    
    AlturaDAO alturaDAO = new AlturaDAO();
    
    public String altura_peso(AlturaDTO alturaDTO)
    {
        return alturaDAO.altura_peso(alturaDTO);
    }
    
}
