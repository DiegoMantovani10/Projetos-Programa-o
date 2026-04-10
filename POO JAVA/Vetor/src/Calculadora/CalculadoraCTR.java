package Calculadora;


public class CalculadoraCTR {
    
     CalculadoraDAO calculadoraDAO = new CalculadoraDAO();
    
    public String calcular(CalculadoraDTO calculadoraDTO)
    {
        return calculadoraDAO.calcular(calculadoraDTO);
    }
    
}
