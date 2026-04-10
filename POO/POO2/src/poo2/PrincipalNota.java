
package poo2;

import javax.swing.JOptionPane;

public class PrincipalNota {
    public static void main(String[] args) {
        Nota nota = new Nota();
        Double n1, n2, n3, p1, p2, p3, media;
        
        n1 = Double.parseDouble(JOptionPane.showInputDialog("Informe a nota 1: "));
        n2 = Double.parseDouble(JOptionPane.showInputDialog("Informe a nota 2: "));
        n3 = Double.parseDouble(JOptionPane.showInputDialog("Informe a nota 3: "));
        p1 = Double.parseDouble(JOptionPane.showInputDialog("Informe a peso 1: "));
        p2 = Double.parseDouble(JOptionPane.showInputDialog("Informe a peso 2: "));
        p3 = Double.parseDouble(JOptionPane.showInputDialog("Informe a peso 3: "));
        
        JOptionPane.showMessageDialog(null, nota.calcularMedia(n1, n2, n3, p1, p2, p3));
    }
}
