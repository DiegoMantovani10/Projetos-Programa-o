package Numeros;


public class Numero {
    
    private int n1, n2;
    private String resp="";
    
    public String contagem(int n1, int n2)
    {
        this.n1 = n1;
        this.n2 = n2;
        
        for(int i=this.n1; i<=this.n2; i++)
        {
          this.resp +=  i + "  ";
        }
        return this.resp;
    }

    
}
