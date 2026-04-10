package herança;

public class VeiculoDAO {

    
    public String imprimiDadosVeiculo(VeiculoDTO veiculoDTO)
    {
        return "A Placa é: " + veiculoDTO.getPlaca() +
                "\nA Cor é: " + veiculoDTO.getCor();
    }
    
}
