package Imoveis;


public class CasaDAO implements ICasaDAO{
 
    private String mensagem;
    
    public String publicarDados(CasaDTO casaDTO)
    {
        this.mensagem = "Enddereço: " + casaDTO.getEndereco()
                +"\nNúmero: " + casaDTO.getNumero()
                +"\nBairro: " + casaDTO.getBairo()
                +"\nCidade: " + casaDTO.getCidade()
                +"\nProprietário: " + casaDTO.getProprietario();
        
        return this.mensagem;
    }
    
}
