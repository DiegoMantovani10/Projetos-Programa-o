package herança_ex03;


public class AlunoDAO extends PessoaDAO{
    
    public String mostrarDadosAluno(AlunoDTO alunoDTO)
    {
        return mostrarDados(alunoDTO) +
               "\nO Prontuário é " + alunoDTO.getProntuario() +
               "\n O Curso é " + alunoDTO.getCurso();
    }
    
}
