package solo_água;

public class Solo_Água
{
    private double agua;
    private String tipo;
    
    public String calcular(double agua)
    {
        this.agua = agua;
        
        if(this.agua <= 10)
        {
         this.tipo = "O Solo é Rochoso";
        }
        
        else if((this.agua <= 40) && (this.agua > 10))
        {
         this.tipo = "O Solo é Firme";
        }
        
        else if ((this.agua <= 80) && (this.agua > 40))
        {
         this.tipo = "O Solo é Pantanoso";
        }
        
        else
        {
         this.tipo = "Quantidade Inválida";
        }
        
        return this.tipo;
                
    }
}
    

    
