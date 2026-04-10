
package herança_ex02;

public class JuridicoDAO extends ClienteDAO{
    
     public String mostraDadosJuri(JuridicoDTO juridicoDTO)
    {
        return mostraDadosCli(juridicoDTO) +
                "\nO CNPJ é " + juridicoDTO.getCnpj()+
               "\nO IE é " + juridicoDTO.getIe();
    }
    
}
