package Letras;
import javax.swing.JOptionPane;

public class Letra_principal {
    
     public static void main(String[] args) {
       String letra;
       Letra letrinha = new Letra();
       letra = JOptionPane.showInputDialog("Informe a letra");
               
       while(!letra.equalsIgnoreCase("x"))
       {
         letrinha.contagem(letra);
         letra = JOptionPane.showInputDialog("Informe a letra");
       }
       JOptionPane.showMessageDialog(null, letrinha.mostrar());
     }
     
}
