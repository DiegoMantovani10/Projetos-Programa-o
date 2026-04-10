package herança_ex03;
import javax.swing.JOptionPane;

public class PessoaVIEW {

  
    public static void main(String[] args) {
        try
        {
        FuncionarioDTO funcionarioDTO = new FuncionarioDTO();
        FuncionarioCTR funcionarioCTR = new FuncionarioCTR();
        
        funcionarioDTO.setNome(JOptionPane.showInputDialog("Informe o nome do Funcionário "));
        funcionarioDTO.setEndereco(JOptionPane.showInputDialog("Informe o Endereço do Funcionário "));
        funcionarioDTO.setTelefone(JOptionPane.showInputDialog("Informe o Telefone do Funcionário "));
        funcionarioDTO.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Informe a Idade do Funcionário ")));
        funcionarioDTO.setSiape(JOptionPane.showInputDialog("Informe o Siape do Funcionário "));
        funcionarioDTO.setFuncao(JOptionPane.showInputDialog("Informe a Função do Funcionário "));
        
        JOptionPane.showMessageDialog(null, funcionarioCTR.mostrarDadosFunc(funcionarioDTO));
        
        AlunoDTO alunoDTO = new AlunoDTO();
        AlunoCTR alunoCTR = new AlunoCTR();
        
        alunoDTO.setNome(JOptionPane.showInputDialog("Informe o nome do Aluno "));
        alunoDTO.setEndereco(JOptionPane.showInputDialog("Informe o Endereço do Aluno "));
        alunoDTO.setTelefone(JOptionPane.showInputDialog("Informe o Telefone do Aluno "));
        alunoDTO.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Informe a Idade do Aluno ")));
        alunoDTO.setProntuario(JOptionPane.showInputDialog("Informe o Prontuário do Aluno "));
        alunoDTO.setCurso(JOptionPane.showInputDialog("Informe o Curso do Aluno "));
        
        JOptionPane.showMessageDialog(null, alunoCTR.mostrarDadosAluno(alunoDTO));
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro 001");
        }
    }
    
}
