public class RegistroCTR {
    
     RegistroDAO registroDAO = new RegistroDAO();
    
    public String gravarFuncionario(RegistroDTO registroDTO)
    {
        return registroDAO.gravarFuncionario(registroDTO);
    }
    
}
