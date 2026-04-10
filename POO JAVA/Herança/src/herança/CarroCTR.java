package herança;

public class CarroCTR extends VeiculoDTO{
    
   CarroDAO carroDAO = new CarroDAO();
   
   public String imprimiDadosCarro(CarroDTO carroDTO)
   {
       return carroDAO.imprimiDadosCarro(carroDTO);
   }
   
}
