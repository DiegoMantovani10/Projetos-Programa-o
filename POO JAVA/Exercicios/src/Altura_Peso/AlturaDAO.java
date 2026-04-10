package Altura_Peso;

public class AlturaDAO {

    
    private String resposta="";
    private String classe;
    
    public String altura_peso(AlturaDTO alturaDTO) {
    
        if(alturaDTO.getAltura()<1.20 && alturaDTO.getPeso()<=60)
        {
           this.classe = "A";
        }
        
        else if((alturaDTO.getAltura()>=1.20 && alturaDTO.getAltura()<=1.70) && (alturaDTO.getPeso()<=60))
        {
            this.classe = "B";
        }
        
        else if(alturaDTO.getAltura()>1.70 && alturaDTO.getPeso()<=60)
        {
            this.classe = "C";
        }
        
        else if((alturaDTO.getAltura()<1.20) && (alturaDTO.getPeso()>=60 && alturaDTO.getPeso()<=90))
        {
            this.classe = "D";
        }
        
        else if((alturaDTO.getAltura()>=1.20 && alturaDTO.getAltura()<=1.70) && (alturaDTO.getPeso()>=60 && alturaDTO.getPeso()<=90))
        {
            this.classe = "E";
        }
        
        else if((alturaDTO.getAltura()>1.70) && (alturaDTO.getPeso()>=60 && alturaDTO.getPeso()<=90))
        {
            this.classe = "F";
        }
        
         else if(alturaDTO.getAltura()<1.20 && alturaDTO.getPeso()>90)
        {
            this.classe = "G";
        }
        
        else if((alturaDTO.getAltura()>=1.20 && alturaDTO.getAltura()<=1.70) && (alturaDTO.getPeso()>90))
        {
            this.classe = "H";
        }
        
         else if(alturaDTO.getAltura()>1.70 && alturaDTO.getPeso()>90)
        {
            this.classe = "I";
        }
        
        this.resposta = "Classe: " + this.classe;
        
        return this.resposta;
    }
}
