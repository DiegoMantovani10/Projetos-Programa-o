package Lanchonete;
import java.text.DecimalFormat;
public class ProdutoDAO {

    boolean valida;
    String conta;
    DecimalFormat decimalformat = new DecimalFormat("#,###.00");
    public boolean somarConta(ProdutoDTO produtoDTO) {
        try {
            valida = true;
            if (produtoDTO.getCodigo() == 1) {
                produtoDTO.setNumero_h(produtoDTO.getNumero_h() + 1);
                produtoDTO.setValor_total(produtoDTO.getValor_total() + 1.50);
            } 
            else {
                if (produtoDTO.getCodigo() == 2) {
                    produtoDTO.setNumero_c(produtoDTO.getNumero_c() + 1);
                    produtoDTO.setValor_total(produtoDTO.getValor_total() + 1.80);
                } 
                else {
                    if (produtoDTO.getCodigo() == 3) {
                        produtoDTO.setNumero_m(produtoDTO.getNumero_m() + 1);
                        produtoDTO.setValor_total(produtoDTO.getValor_total() + 1.20);
                    } 
                    else {
                        if (produtoDTO.getCodigo() == 4) {
                            produtoDTO.setNumero_a(produtoDTO.getNumero_a() + 1);
                            produtoDTO.setValor_total(produtoDTO.getValor_total() + 2.00);
                        } 
                        else {
                            if (produtoDTO.getCodigo() == 5) {
                                produtoDTO.setNumero_q(produtoDTO.getNumero_q() + 1);
                                produtoDTO.setValor_total(produtoDTO.getValor_total() + 1.00);
                            } 
                            else {
                                if (produtoDTO.getCodigo() != 0) {
                                    valida = false;
                                }
                            }
                        }
                    }
                }
            }
            return this.valida;
        } // fecha o try
        catch (Exception e) {
            System.out.println("Erro 001");
            return this.valida = false;
        } // fecha o catch
    } // fecha o metodo

    public String imprimirConta(ProdutoDTO produtoDTO) {
        try {
            this.conta = "===========================================";
            this.conta += "\nProduto     | Quantidade    | Valor     ";
            this.conta += "\n===========================================";

            if (produtoDTO.getNumero_h() >= 1) {
                this.conta += "\nHamburger           " + produtoDTO.getNumero_h() + "               R$" + produtoDTO.getNumero_h() * 1.50;
            }
            if (produtoDTO.getNumero_c() >= 1) {
                this.conta += "\nCheeseburger     " + produtoDTO.getNumero_c() + "               R$" + produtoDTO.getNumero_c() * 1.80;
            }
            if (produtoDTO.getNumero_m() >= 1) {
                    this.conta += "\nMisto Quente     " + produtoDTO.getNumero_m() + "               R$" + produtoDTO.getNumero_m() * 1.20;
            }
            if (produtoDTO.getNumero_a() >= 1) {
                this.conta += "\nAmericano           " + produtoDTO.getNumero_a() + "               R$" + produtoDTO.getNumero_a() * 2.00;
            }
            if (produtoDTO.getNumero_q() >= 1) {
                this.conta += "\nQueijo Prato        " + produtoDTO.getNumero_q() + "               R$" + produtoDTO.getNumero_q() * 1.0;
            }

            this.conta += "\n===========================================";
            this.conta += "\nTotal:   R$" + decimalformat.format(produtoDTO.getValor_total());
            //this.conta += "\nTotal:   R$" + produtoDTO.getValor_total();
        }
        catch (Exception e) {
            System.out.println("Erro 002");
        }
        
        return this.conta;
    }
}