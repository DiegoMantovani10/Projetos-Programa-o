package Numeros;

public class NumerosDAO {
    
 private String resposta="";
 public String verificarPosicao(NumerosDTO numerosDTO)
 {
   int n[] = numerosDTO.getN();
   for(int cont = 0; cont < n.length; cont++)
   {
       if(cont % 2 == 0)
       {
           this.resposta += n[cont] + "\n";
       }
   }
   return this.resposta;
 }
    
}
