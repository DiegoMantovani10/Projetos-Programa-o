package Maior_Menor;


public class MaiorMenor {
    
    private int n1, maior, menor, cont;
    
    public void verificar_numeros(int n1, int cont)
    {
        this.n1 = n1;
        this.cont = cont;
        
        if(this.cont == 0)
        {
          this.maior = this.n1;
          this.menor = this.n1;
        }
        
        else if(this.n1 > this.maior)
        {
            this.maior = this.n1;
        }
        
        
        else if(this.n1 < this.menor)
        {
            this.menor = this.n1;
        }   
        
    }
    
        public int verificar_maior()
        {
            return this.maior;
        }
    
        public int verificar_menor()
        {
            return this.menor;
        }
}
