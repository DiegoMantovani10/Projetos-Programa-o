

public class ClienteCTR1 {
    
    ClienteDAO1 clienteDAO1 = new ClienteDAO1();
    
    public String mostrarNomeRg(ClienteDTO1 clienteDTO1)
    {
        return clienteDAO1.mostrarNomeRg(clienteDTO1);
    }
    
    public String mostrarNomeIdade(ClienteDTO1 clienteDTO1)
    {
        return clienteDAO1.mostrarNomeIdade(clienteDTO1);
    }
    
}