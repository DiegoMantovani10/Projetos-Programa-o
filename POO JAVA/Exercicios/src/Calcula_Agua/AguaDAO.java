package Calcula_Agua;


public class AguaDAO {
    
    private int agua;
    private String resposta="";
    
    public String calcular_agua(AguaDTO aguaDTO)
    {
        this.agua = aguaDTO.getAgua();
        
        if((this.agua > 0) && (this.agua <= 10))
        {
            this.resposta = "O Solo é Rochoso";
        }
        else
        {
            if((this.agua > 10) && (this.agua <= 40))
            {
                this.resposta = "O Solo é Firme";
            }
            
            else
            {
                if((this.agua > 40) && (this.agua <= 80))
            {
                this.resposta = "O Solo é Pantanoso";
            }
                
            
                else
                {
                    this.resposta = "Quantidade de água inválida";
                }
            }  
            
        }
        return this.resposta;
    }

    }
