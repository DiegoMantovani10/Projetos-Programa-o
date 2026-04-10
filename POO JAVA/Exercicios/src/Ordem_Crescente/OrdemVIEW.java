package Ordem_Crescente;

import javax.swing.JOptionPane;

public class OrdemVIEW {
    public static void main(String[] args) {

        OrdemDTO ordemDTO = new OrdemDTO();
        
        try
        {
        String input1 = JOptionPane.showInputDialog("Digite o primeiro número:");
        ordemDTO.setNum1(Integer.parseInt(input1));

        String input2 = JOptionPane.showInputDialog("Digite o segundo número:");
        ordemDTO.setNum2(Integer.parseInt(input2));

        String input3 = JOptionPane.showInputDialog("Digite o terceiro número:");
        ordemDTO.setNum3(Integer.parseInt(input3));

        OrdemCTR ordemCTR = new OrdemCTR();
        String resultado = ordemCTR.ordenar_Numeros(ordemDTO);

        JOptionPane.showMessageDialog(null, resultado);
        }
        catch(Exception e)
                {
                    JOptionPane.showMessageDialog(null, "Erro no Sistema: " + e.getMessage());
                }
    }
}
