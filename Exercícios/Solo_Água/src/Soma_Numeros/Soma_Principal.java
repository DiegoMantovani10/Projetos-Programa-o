package Soma_Numeros;
import javax.swing.JOptionPane;


public class Soma_Principal {
    public static void main(String[] args)
    {
      Soma soma = new Soma();  
      
                      for(int i=0; i<10; i++)
                      {
                      soma.contagem(
                      Integer.parseInt(JOptionPane.showInputDialog("Digite um número: ")));
                      }
                      
                      JOptionPane.showMessageDialog(null,
                      "A soma dos números é: " + soma.mostra_soma());
    }
}
