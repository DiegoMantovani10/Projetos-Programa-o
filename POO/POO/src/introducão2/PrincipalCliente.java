package introducão2;

import javax.swing.JOptionPane;

public class PrincipalCliente {
    
    public static void main(String[] args) {
    
    Cliente cliente = new Cliente();
    
    cliente.mostrar(JOptionPane.showInputDialog("Informe o nome"),
                    JOptionPane.showInputDialog("Informe o RG"));
    
    cliente.mostrarNome(JOptionPane.showInputDialog("Informe o nome 2"));
}
}
