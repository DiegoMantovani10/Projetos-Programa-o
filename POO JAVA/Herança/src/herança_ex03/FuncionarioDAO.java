package herança_ex03;


public class FuncionarioDAO extends PessoaDAO{
    
    public String mostrarDadosFunc(FuncionarioDTO funcionarioDTO)
    {
        return mostrarDados(funcionarioDTO)+
               "\nA Siope é " + funcionarioDTO.getSiape() +
               "\nA Função é " + funcionarioDTO.getFuncao() +
                calculaAposentadoria(funcionarioDTO.getIdade());
    }
    
    private String calculaAposentadoria(int idade)
    {
        if(idade<60)
        {
            return "\n Faltam " + (60 - idade) + "anos para se aposentar";
        }
        else
        {
            return "\nO servidor já possui idade para se aposentar";
        }
    }
    
}
