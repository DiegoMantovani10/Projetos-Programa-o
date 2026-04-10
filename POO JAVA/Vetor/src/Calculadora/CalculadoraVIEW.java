package Calculadora;
import javax.swing.JOptionPane;

public class CalculadoraVIEW {


    public static void main(String[] args) {
        
        CalculadoraDTO calculadoraDTO = new CalculadoraDTO();
        CalculadoraCTR calculadoraCTR = new CalculadoraCTR();
        
        int num1[] = new int[10];
        int num2[] = new int[10];
        String opc="";
        
        opc = JOptionPane.showInputDialog("Informe a opração que deseja realizar: " +
                "\nA - Adição" +
                "\nS - Subtração" +
                "\nM - Multiplicação" +
                "\nD - Divisão");
        
        calculadoraDTO.setOpc(opc);
        
        for(int cont=0; cont<10; cont++)
        {
            num1[cont] = Integer.parseInt(JOptionPane.showInputDialog("Informe o número para a posição " + (cont+1) + " do Vetor 1: "));
            calculadoraDTO.setN1(num1);
        }
        
        for(int cont=0; cont<10; cont++)
        {
            num2[cont] = Integer.parseInt(JOptionPane.showInputDialog("Informe o número para a posição " + (cont+1) + " do Vetor 2: "));
            calculadoraDTO.setN2(num2);
        }
        
        
        JOptionPane.showMessageDialog(null, calculadoraCTR.calcular(calculadoraDTO));
    }   
   }
    
