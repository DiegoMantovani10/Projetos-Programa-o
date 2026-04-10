
package herança_ex03;


public class FuncionarioCTR extends PessoaDTO{
    
    FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    
    public String mostrarDadosFunc(FuncionarioDTO funcionarioDTO)
    {
        return funcionarioDAO.mostrarDadosFunc(funcionarioDTO);
    }
    
}
