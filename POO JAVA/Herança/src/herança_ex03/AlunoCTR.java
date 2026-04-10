
package herança_ex03;


public class AlunoCTR extends PessoaDTO{
    
    AlunoDAO alunoDAO = new AlunoDAO();
    
    public String mostrarDadosAluno(AlunoDTO alunoDTO)
    {
        return alunoDAO.mostrarDadosAluno(alunoDTO);
    }
    
}
