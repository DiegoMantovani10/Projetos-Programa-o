package Encapsulamento_Ex02;

import javax.swing.JOptionPane;

public class FuncionarioVIEW {
    public static void main(String args[])
    {
        try
        {
            FuncionarioDTO funcionarioDTO = new FuncionarioDTO();
            FuncionarioCTR funcionarioCTR = new FuncionarioCTR();
            
            funcionarioDTO.setCodigo(Integer.parseInt(JOptionPane.showInputDialog("Digite o Código")));
            funcionarioDTO.setTelefone(JOptionPane.showInputDialog("Digite o Telefone"));
            
            JOptionPane.showMessageDialog(null, funcionarioCTR.imprimir(funcionarioDTO));
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro no Sistema: " + e.getMessage());
        }
    }
}
