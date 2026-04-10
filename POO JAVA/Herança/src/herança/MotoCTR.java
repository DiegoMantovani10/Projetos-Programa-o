
package herança;


public class MotoCTR extends VeiculoDTO{
    
    MotoDAO motoDAO = new MotoDAO();
   
   public String imprimiDadosMoto(MotoDTO motoDTO)
   {
       return motoDAO.imprimiDadosMoto(motoDTO);
   }
    
}
