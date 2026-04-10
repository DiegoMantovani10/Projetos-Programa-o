package herança_ex02;

import javax.swing.JOptionPane;

public class ClienteVIEW {

    public static void main(String[] args) {
        
        try
        {
        FisicoDTO fisicoDTO = new FisicoDTO();
        FisicoCTR fisicoCTR = new FisicoCTR();
        
        fisicoDTO.setNome(JOptionPane.showInputDialog("Informe o nome do Cliente Físico "));
        fisicoDTO.setEndereco(JOptionPane.showInputDialog("Informe o endereço do Cliente Físico "));
        fisicoDTO.setNumero(Integer.parseInt(JOptionPane.showInputDialog("Informe o número do Cliente Físico ")));
        fisicoDTO.setCidade(JOptionPane.showInputDialog("Informe a Cidade do Cliente Físico "));
        fisicoDTO.setEstado(JOptionPane.showInputDialog("Informe o Estado do Cliente Físico "));
        fisicoDTO.setCpf(JOptionPane.showInputDialog("Informe o CPF do Cliente Físico "));
        fisicoDTO.setRg(JOptionPane.showInputDialog("Informe o RG do Cliente Físico "));
        
        JOptionPane.showMessageDialog(null, fisicoCTR.mostraDadosFisi(fisicoDTO));
        
        JuridicoDTO juridicoDTO = new JuridicoDTO();
        JuridicoCTR juridicoCTR = new JuridicoCTR();
        
        juridicoDTO.setNome(JOptionPane.showInputDialog("Informe o nome do Cliente Jurídico "));
        juridicoDTO.setEndereco(JOptionPane.showInputDialog("Informe o endereço do Cliente Jurídico "));
        juridicoDTO.setNumero(Integer.parseInt(JOptionPane.showInputDialog("Informe o número do Cliente Jurídico ")));
        juridicoDTO.setCidade(JOptionPane.showInputDialog("Informe a Cidade do Cliente Jurídico "));
        juridicoDTO.setEstado(JOptionPane.showInputDialog("Informe o Estado do Cliente Jurídico "));
        juridicoDTO.setCnpj(JOptionPane.showInputDialog("Informe o CNPJ do Cliente Jurídico "));
        juridicoDTO.setIe(JOptionPane.showInputDialog("Informe o IE do Cliente Jurídico "));
        
        JOptionPane.showMessageDialog(null, juridicoCTR.mostraDadosJuri(juridicoDTO));
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro 001");
        }
                
    }
    
}
