package Letras;


public class Letra {
   private int soma;
   private String letra;
   
   public void contagem(String letra)
   {
      this.letra = letra;
      this.soma += 1;
   }
   
   public int mostrar()
   {
       return this.soma;
   }
}
