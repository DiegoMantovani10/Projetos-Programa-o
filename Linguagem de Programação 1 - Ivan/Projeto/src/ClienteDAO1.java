

public class ClienteDAO1 {
    
    public String mostrarNomeRg(ClienteDTO1 clienteDTO1)
    {
        return "O nome informado foi: " + clienteDTO1.getNome()
                +"\n O RG informado foi: " + clienteDTO1.getRg();
    }
    
    public String mostrarNomeIdade(ClienteDTO1 clienteDTO1)
    {
        return "\n O nome informado foi: " + clienteDTO1.getNome()
                +"\n A idade informada foi: " + clienteDTO1.getIdade();
    }
    
}
