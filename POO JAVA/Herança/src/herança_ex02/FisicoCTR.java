package herança_ex02;


public class FisicoCTR extends ClienteDTO{
   
    FisicoDAO fisicoDAO = new FisicoDAO();
   
   public String mostraDadosFisi(FisicoDTO fisicoDTO)
   {
       return fisicoDAO.mostraDadosFisi(fisicoDTO);
   }
    
}
