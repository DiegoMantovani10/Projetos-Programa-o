package Lanchonete;

public class ProdutoCTR {

    ProdutoDAO produtoDAO = new ProdutoDAO();
    public boolean somarConta(ProdutoDTO produtoDTO) {
        return produtoDAO.somarConta(produtoDTO);    
    } 

    public String imprimirConta(ProdutoDTO produtoDTO) {
        return produtoDAO.imprimirConta(produtoDTO);
    }
}