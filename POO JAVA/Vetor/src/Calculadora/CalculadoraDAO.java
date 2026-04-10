package Calculadora;

public class CalculadoraDAO {
    
     private double[] n3 = new double[10];
     private String resposta="", vetor1="", vetor2="", vetor3="";
     
     
     
     public String calcular(CalculadoraDTO calculadoraDTO)
     {
         int n1[] = calculadoraDTO.getN1();
         int n2[] = calculadoraDTO.getN2();
         
         if (calculadoraDTO.getOpc().equalsIgnoreCase("A"))
         {
            for(int cont = 0; cont < n1.length; cont++)
            {
             this.vetor1 += n1[cont] + "   ";
            }
            
            for(int cont = 0; cont < n2.length; cont++)
            {
             this.vetor2 += n2[cont] + "   ";
            }
            
            for(int cont = 0; cont < n3.length; cont++)
            {
             this.vetor3 += (n1[cont] + n2[cont]) + "   ";
            }
            this.resposta = "A soma dos vetores é igual à: " + vetor3;
         }
         
            else
         {
            if (calculadoraDTO.getOpc().equalsIgnoreCase("S"))
            {
            for(int cont = 0; cont < n1.length; cont++)
            {
             this.vetor1 += n1[cont] + "   ";
            }
            
            for(int cont = 0; cont < n2.length; cont++)
            {
             this.vetor2 += n2[cont] + "   ";
            }
            
            for(int cont = 0; cont < n3.length; cont++)
            {
             this.vetor3 += (n1[cont] - n2[cont]) + "   ";
            }
            this.resposta = "A subtração dos vetores é igual à: " + vetor3;
         }
           else
            {
             if (calculadoraDTO.getOpc().equalsIgnoreCase("M"))
         {
            for(int cont = 0; cont < n1.length; cont++)
            {
             this.vetor1 += n1[cont] + "   ";
            }
            
            for(int cont = 0; cont < n2.length; cont++)
            {
             this.vetor2 += n2[cont] + "   ";
            }
            
            for(int cont = 0; cont < n3.length; cont++)
            {
             this.vetor3 += (n1[cont] * n2[cont]) + "   ";
            }
            this.resposta = "A multiplicação dos vetores é igual à: " + vetor3;
         }
         
             else
             {
               if (calculadoraDTO.getOpc().equalsIgnoreCase("D"))
         {
            for(int cont = 0; cont < n1.length; cont++)
            {
             this.vetor1 += n1[cont] + "   ";
            }
            
            for(int cont = 0; cont < n2.length; cont++)
            {
             this.vetor2 += n2[cont] + "   ";
            }
            
            for(int cont = 0; cont < n3.length; cont++)
            {
             this.vetor3 += (n1[cont] / n2[cont]) + "   ";
            }
            this.resposta = "A divisão dos vetores é igual à: " + vetor3;
         }
             }
           }
         }
               
               return this.resposta;
     }
     
}
