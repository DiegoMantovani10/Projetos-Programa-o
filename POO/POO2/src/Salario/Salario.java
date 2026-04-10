
package Salario;


public class Salario {
    private double sal, aumento, calculo;
    
    public double calculoSalario(double sal, double aumento) {
        this.sal = sal;
        this.aumento = aumento;
        
        this.calculo = this.sal + (this.sal*(this.aumento/100));
        
        return this.calculo;
    }
}
