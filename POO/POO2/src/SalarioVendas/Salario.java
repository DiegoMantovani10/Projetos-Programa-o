
package SalarioVendas;

public class Salario {
    private double sal, comissao, vendas, calculo;
    
    public String vendasSalario(double sal, double vendas) {
        this.sal = sal;
        this.vendas = vendas;
        
        this.comissao = this.vendas*0.04;
        
        this.calculo = this.sal + this.comissao;
        
        return "O valor da comissão foi: " + this.comissao + "\n O valor do salário é: " + this.calculo;
    }
}
