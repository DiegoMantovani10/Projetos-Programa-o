package Consoante_Vogal;


public class Vogal {
        private String letra, resp;
    private int a, e, i, o, u, consoante;
    
    public void contagem(String letra){
        this.letra = letra;
      if(letra.equalsIgnoreCase("a")){
        this.a++;  
      } 
      else{ 
          if(letra.equalsIgnoreCase("e")){
      
        this.e++;  
    }
       
      else{
              if(letra.equalsIgnoreCase("i")){
      
        this.i++;  
      }
        
      else{
              if(letra.equalsIgnoreCase("o")){
      
        this.o++;  
      }
         
              else{
                  if(letra.equalsIgnoreCase("u")){
      
        this.u++;  
      }
      
                  else{
                      if(!letra.equalsIgnoreCase("0")){
      
        this.consoante++;  
      }
    }
              }
              }
          }
      }
    }
              
    public String mostrar()
    {
        this.resp = "O número de vogal A é: " + this.a
                +"\nO número de vogal E é: " + this.e
                +"\nO número de vogal I é: " + this.i
                +"\nO número de vogal O é: " + this.o
                +"\nO número de vogal U é: " + this.u
                +"\nO número de consoantes é: " + this.consoante;
        return this.resp;
    }
    
}
