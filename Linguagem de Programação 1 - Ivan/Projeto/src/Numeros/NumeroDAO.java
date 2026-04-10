package Numeros;

public class NumeroDAO {
    
    public String ordenarNumeros(NumeroDTO numeroDTO)
    {
        int n1 = numeroDTO.getN1();
        int n2 = numeroDTO.getN2();
        int n3 = numeroDTO.getN3();
        int n4 = numeroDTO.getN4();
        
        if (n1 >= n2 && n2 >= n3) {
            return "A ordem decrescente é: " + n1 + " - " + n2 + " - " + n3 + " - " + n4;
        }
        else if (n1 >= n3 && n3 >= n2) {
            return "A ordem decrescente é: " + n1 + " - " + n3 + " - " + n2;
        }
        else if (n2 >= n1 && n1 >= n3) {
            return "A ordem decrescente é: " + n2 + " - " + n1 + " - " + n3;
        }
        else if (n2 >= n3 && n3 >= n1) {
            return "A ordem decrescente é: " + n2 + " - " + n3 + " - " + n1;
        }
        else if (n3 >= n1 && n1 >= n2) {
            return "A ordem decrescente é: " + n3 + " - " + n1 + " - " + n2;
        }
        else {
            return "A ordem decrescente é: " + n3 + " - " + n2 + " - " + n1;
        }
        
    }
    
}
