package Tabuadas;


public class Tabuada {
    
    private int numero;
    private String imprimir="";
    
    public String calcular_Tabuada(int numero)
    {
        this.numero = numero;
        
        for(int i = 1; i<=10; i++)
        {
         this.imprimir = this.imprimir + "\n" +
                 i + " X " +
                 this.numero + " = " + i*this.numero;
        }
        return this.imprimir;
    }
}
