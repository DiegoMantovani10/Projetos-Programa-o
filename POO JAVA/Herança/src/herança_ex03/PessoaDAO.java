package herança_ex03;


public class PessoaDAO {
    
    public String mostrarDados(PessoaDTO pessoaDTO)
    {
       return "O Nome é " + pessoaDTO.getNome() +
               "\nO Endereço é " + pessoaDTO.getEndereco() +
               "\nO Telefone é " + pessoaDTO.getTelefone()+
               "\nA Idade é " + pessoaDTO.getIdade();
    }
    
}
