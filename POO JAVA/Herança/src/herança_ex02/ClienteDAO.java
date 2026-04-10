package herança_ex02;


public class ClienteDAO {
    
    public String mostraDadosCli(ClienteDTO clienteDTO)
    {
        return "O Nome é " + clienteDTO.getNome() +
               "\nO Endereço é " + clienteDTO.getEndereco() +
               "\nO Número é " + clienteDTO.getNumero() +
               "\nA Cidade é " + clienteDTO.getCidade() +
               "\nO Estado é " + clienteDTO.getEstado();
    }
    
}
