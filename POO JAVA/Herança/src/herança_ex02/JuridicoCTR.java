package herança_ex02;


public class JuridicoCTR extends ClienteDTO{
    
    JuridicoDAO juridicoDAO = new JuridicoDAO();
   
   public String mostraDadosJuri(JuridicoDTO juridicoDTO)
   {
       return juridicoDAO.mostraDadosJuri(juridicoDTO);
   }
    
}
