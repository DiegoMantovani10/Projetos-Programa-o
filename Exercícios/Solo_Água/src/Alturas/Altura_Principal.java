package Alturas;
import javax.swing.JOptionPane;

public class Altura_Principal {
    public static void main(String[] args)
    {
        Altura altura = new Altura();
        
        for(int i=0; i<20; i++)
        {
            altura.verificar_altura(
                    Double.parseDouble(JOptionPane.showInputDialog("Informe sua altura (em metros): ")));
        }
        JOptionPane.showMessageDialog(null, "A média das alturas é: " + String.format("%.2f", altura.mostrar_media()));
        
        JOptionPane.showMessageDialog(null, "Quantidade de pessoas que possuem altura maior ou igual a 2 metros: " + altura.testar_altura());
    }
}
