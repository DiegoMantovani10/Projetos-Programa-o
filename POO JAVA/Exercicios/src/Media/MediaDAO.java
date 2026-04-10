package Media;


public class MediaDAO {
    
    private double mediaf;
    private String resposta="";
    
    public String calcular_media(MediaDTO mediaDTO)
    {
        this.mediaf = (mediaDTO.getNota1() + mediaDTO.getNota2())/2;
        
        if(this.mediaf > 7)
        {
            this.resposta = "A média foi: " + this.mediaf + "   Aluno APROVADO";
        }
        else
        {
            if((this.mediaf >=4) && (this.mediaf < 7))
            {
                this.resposta = "A média foi: " + this.mediaf + "   Aluno de RECUPERAÇÃO";
            }
            
            else
        {
              this.resposta = "A média foi: " + this.mediaf + "   Aluno REPROVADO";
        }
            
        }
        
        return this.resposta;
        
    }
    
}
