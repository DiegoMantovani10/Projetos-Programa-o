
package Lanchonete;

import javax.swing.JOptionPane;
public class ProdutoVIEW {

    public static void main(String args[]) {
        try {
            ProdutoCTR produtoCTR = new ProdutoCTR();
            ProdutoDTO produtoDTO = new ProdutoDTO();

            do {

                produtoDTO.setCodigo(Integer.parseInt(
                        JOptionPane.showInputDialog("Digite a opção: \n "
                        + "1 - Hamburger \n "
                        + "2 - Cheeseburger \n "
                        + "3 - Misto Quente \n "
                        + "4 - Americano \n "
                        + "5 - Queijo Prato \n "
                        + "0 - Fechar a conta.")));

                if (!produtoCTR.somarConta(produtoDTO)) {
                    JOptionPane.showMessageDialog(null, "Opção Inválida");
                }
            }while (produtoDTO.getCodigo() != 0);

            JOptionPane.showMessageDialog(null,
                produtoCTR.imprimirConta(produtoDTO));

        }
        catch (Exception e) {
            System.out.println("Erro 003");
        } 
    }
} 