package Ordem_Crescente;

public class OrdemDAO {

    public String ordenar_Numeros(OrdemDTO tres_numerosDTO) {
        int n1 = tres_numerosDTO.getNum1();
        int n2 = tres_numerosDTO.getNum2();
        int n3 = tres_numerosDTO.getNum3();

        if (n1 <= n2 && n2 <= n3) {
            return "A ordem crescente é: " + n1 + " - " + n2 + " - " + n3;
        }
        else if (n1 <= n3 && n3 <= n2) {
            return "A ordem crescente é: " + n1 + " - " + n3 + " - " + n2;
        }
        else if (n2 <= n1 && n1 <= n3) {
            return "A ordem crescente é: " + n2 + " - " + n1 + " - " + n3;
        }
        else if (n2 <= n3 && n3 <= n1) {
            return "A ordem crescente é: " + n2 + " - " + n3 + " - " + n1;
        }
        else if (n3 <= n1 && n1 <= n2) {
            return "A ordem crescente é: " + n3 + " - " + n1 + " - " + n2;
        }
        else {
            return "A ordem crescente é: " + n3 + " - " + n2 + " - " + n1;
        }
    }
}
