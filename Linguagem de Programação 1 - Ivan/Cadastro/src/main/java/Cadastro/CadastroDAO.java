package Cadastro;

public class CadastroDAO {
    
    public String mostrarNomeRg(CadastroDTO cadastroDTO)
    {
        return "O nome informado foi: " + cadastroDTO.getNome()
                +"\n O RG informado foi: " + cadastroDTO.getRg();
    }
    
    public String mostrarNomeIdade(CadastroDTO cadastroDTO)
    {
        return "\n O nome informado foi: " + cadastroDTO.getNome()
                +"\n A idade informada foi: " + cadastroDTO.getIdade();
    }
    
}
