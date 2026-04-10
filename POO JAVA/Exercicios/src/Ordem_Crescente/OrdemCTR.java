package Ordem_Crescente;

public class OrdemCTR {
    OrdemDAO ordemDAO = new OrdemDAO();

    public String ordenar_Numeros(OrdemDTO ordemDTO) {
        return ordemDAO.ordenar_Numeros(ordemDTO);
    }
}
