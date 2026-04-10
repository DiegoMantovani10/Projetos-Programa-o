package herança_ex02;


public class FisicoDAO extends ClienteDAO{
    
    public String mostraDadosFisi(FisicoDTO fisicoDTO)
    {
        return mostraDadosCli(fisicoDTO) + 
                "\nO CPF é " + fisicoDTO.getCpf() +
               "\nO RG é " + fisicoDTO.getRg();
    }
    
}

