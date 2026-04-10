package Do_While;


public class Numero {
    private int soma, num;
    
    
    public void somar(int num)
    {
    this.num = num;
    this.soma += this.num; 
    }
    
    public int mostra()
    {
        return this.soma;
    }
}
