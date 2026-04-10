package Inverso;

public class InversoDAO {
    
    private int[] n = new int[20];
    private String resposta="";
    public String posicaoInversa(InversoDTO inversoDTO)
    {
    int n[] = inversoDTO.getN();
    for(int cont = 19; cont >= 0; cont--)
    {
           this.resposta += n[cont] + "   ";
    }
    return this.resposta;
    } 
    
}
