package Multiplicar;


public class MultiplicarDAO {
   
    private int[] n1 = new int[20];
    private int[] n2 = new int[20];
    private int[] n3 = new int[20];
    private String resposta="", vetor1="", vetor2="", vetor3="";
    
    public String multiplicar(MultiplicarDTO multiplicarDTO)
    {
    int n1[] = multiplicarDTO.getN1();
    for(int cont = 0; cont < n1.length; cont++)
    {
           this.vetor1 += n1[cont] + "   ";
    }
    
    int n2[] = multiplicarDTO.getN2();
    for(int cont = 0; cont < n2.length; cont++)
    {
           this.vetor2 += n2[cont] + "   ";
    }
    
    for(int cont = 0; cont < n3.length; cont++)
    {
        this.vetor3 += (n1[cont] * n2[cont]) + "   ";
    }
    
    this.resposta = "Vetor 1:   " + vetor1
            +"\nVetor 2:   " + vetor2
            +"\nVetor 3:   " + vetor3;
    
    return this.resposta;
    } 
    
}
