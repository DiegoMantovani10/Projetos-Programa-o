
package Alturas;


public class Altura {
    
    private double alt, media, soma;
    private int maior;
    
    public void verificar_altura(double alt)
    {
        this.alt = alt;
        this.soma += alt;
        this.media = this.soma / 20;
    }
    
    public double mostrar_media()
    {
        return this.media;
    }
    
    public int testar_altura()
    {
        if(this.alt >= 2)
        {
            this.maior += 1;
        }
        return this.maior;
    }
    
}
