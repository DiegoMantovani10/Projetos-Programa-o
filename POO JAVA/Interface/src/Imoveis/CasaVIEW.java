package Imoveis;
import javax.swing.JOptionPane;

public class CasaVIEW {

    public static void main(String[] args) {
        
        CasaDTO casaDTO = new CasaDTO();
        CasaCTR casaCTR = new CasaCTR();
        
        casaDTO.setEndereco(JOptionPane.showInputDialog("Informe o endereço da casa: "));
        casaDTO.setNumero(Integer.parseInt(JOptionPane.showInputDialog("Informe o número da casa: ")));
        casaDTO.setBairo(JOptionPane.showInputDialog("Informe o Bairro: "));
        casaDTO.setCidade(JOptionPane.showInputDialog("Informe a Cidade: "));
        casaDTO.setProprietario(JOptionPane.showInputDialog("Informe o proprietário da casa: "));
        
        JOptionPane.showMessageDialog(null, casaCTR.publicarDados(casaDTO));
        
    }
    
}
