package Soma_Numeros;


public class Soma {
   
   private int n1, somar;
   
   public void contagem (int n1)
   {
    this.n1 = n1;
    
    this.somar += n1; 
   }
   
   public int mostra_soma()
   {
     return this.somar;
   }
   
}
