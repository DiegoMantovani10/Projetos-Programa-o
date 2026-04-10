package Cadastro;

public class CadastroCTR {
    
    CadastroDAO cadastroDAO = new CadastroDAO();
    
    public String mostrarNomeRg(CadastroDTO cadastroDTO)
    {
        return cadastroDAO.mostrarNomeRg(cadastroDTO);
    }
    
    public String mostrarNomeIdade(CadastroDTO cadastroDTO)
    {
        return cadastroDAO.mostrarNomeIdade(cadastroDTO);
    }
    
}