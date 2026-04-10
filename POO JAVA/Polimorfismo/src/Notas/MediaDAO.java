package Notas;


public class MediaDAO {
    
    private String resp;
    public void calcularMedia(MediaDTO mediaDTO){
    
        if(mediaDTO.getTipo() == 1){
            calcularMedia(mediaDTO.getN1(), mediaDTO.getN2());
        }
        else{
            if(mediaDTO.getTipo() == 2){
                calcularMedia(mediaDTO.getN1(), mediaDTO.getN2(), mediaDTO.getN3());
            }
            else{
                if(mediaDTO.getTipo() == 3){
                    calcularMedia(mediaDTO.getN1(), mediaDTO.getN2(), mediaDTO.getN3(), mediaDTO.getN4());
                }
                else{
                    this.resp = "O tipo de cálculo escolhido está incorreto";
                }
            }
        }   
    }
    
    private void calcularMedia(double n1, double n2){
        this.resp = "Média: " + (n1 + n2) / 2;
    }
    
    private void calcularMedia(double n1, double n2, double n3){
        this.resp = "Média: " + (n1 + n2 + n3) / 3;
    }
    
    private void calcularMedia(double n1, double n2, double n3, double n4){
        this.resp = "Média: " + (n1 + n2 + n3 + n4) / 4;
    }
    
    public String imprimir(){
        return this.resp;
    }
    
}