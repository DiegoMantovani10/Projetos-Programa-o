 package Maior_Menor;
 import javax.swing.JOptionPane;
 
public class MaiorMenor_Principal {
     public static void main(String[] args)
     {
         MaiorMenor maiormenor = new MaiorMenor();
         
         for(int cont=0; cont<10; cont++)
         {
            maiormenor.verificar_numeros(
            Integer.parseInt(JOptionPane.showInputDialog("Digite um número: ")),cont);
         }
         
         JOptionPane.showMessageDialog(null, "O maior número é: " + maiormenor.verificar_maior());
         JOptionPane.showMessageDialog(null, "O menor número é: " + maiormenor.verificar_menor());
         
     }
}
