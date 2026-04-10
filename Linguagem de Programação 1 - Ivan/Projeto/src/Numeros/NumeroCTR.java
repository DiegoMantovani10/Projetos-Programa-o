package Numeros;

public class NumeroCTR {
    
    NumeroDAO numeroDAO = new NumeroDAO();

    public String ordenar_Numeros(NumeroDTO numeroDTO) {
        return NumeroDAO.ordenarNumeros(numeroDTO);
    }
}
