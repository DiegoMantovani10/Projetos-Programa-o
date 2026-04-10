public class RegistroDAO {
    
    public String gravarFuncionario(RegistroDTO registroDTO)
         {
          return "Os dados gravados são: " +
                  "\nNome: " + registroDTO.getNome() +
                  "\nLogradouro: " + registroDTO.getLogradouro() +
                  "\nNúmero: " + registroDTO.getNumero() +
                  "\nBairro: " + registroDTO.getBairro() +
                  "\nCidade: " + registroDTO.getCidade() +
                  "\nEstado: " + registroDTO.getEstado() +
                  "\nCPF: " + registroDTO.getCpf() +
                  "\nCEP: " + registroDTO.getCep() +
                  "\nRG: " + registroDTO.getRg();
         }
}
