package Cadastro;
import javax.swing.JOptionPane;

public class CadastroVIEW {
 
    public static void main(String[] args) {
        
        try
        {
        CadastroDTO cadastroDTO = new CadastroDTO();
        CadastroCTR cadastroCTR = new CadastroCTR();
        
        cadastroDTO.setNome(JOptionPane.showInputDialog("Informe o seu Nome"));
        cadastroDTO.setRg(JOptionPane.showInputDialog("Informe o seu RG"));
        cadastroDTO.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Informe a sua Idade")));
        
        JOptionPane.showMessageDialog(null, cadastroCTR.mostrarNomeRg(cadastroDTO));
        JOptionPane.showMessageDialog(null, cadastroCTR.mostrarNomeIdade(cadastroDTO));
        }
        
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro no sistema" + e.getMessage());
        }
        
    }
    
}
