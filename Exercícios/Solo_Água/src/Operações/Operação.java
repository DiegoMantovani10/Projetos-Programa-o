package Operações;


public class Operação {
    
    private int opc, n1, n2;
    
    public String calcular(int opc, int n1, int n2)
    {
     this.opc = opc;
     this.n1 = n1;
     this.n2 = n2;
     
     switch(this.opc)
     {
         case 1:
             return "O resultado é: " + (this.n1 + this.n2);
         
         case 2:
             return "O resultado é: " + (this.n1 - this.n2);
             
         default:
             return "Operação inválida";
     }
    }
    
    
    
}
