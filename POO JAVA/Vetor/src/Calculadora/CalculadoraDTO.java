package Calculadora;


public class CalculadoraDTO {
    
    private int n1[] = new int[10];
    private int n2[] = new int[10];
    private String opc;

    public int[] getN1() {
        return n1;
    }

    public void setN1(int[] n1) {
        this.n1 = n1;
    }

    public int[] getN2() {
        return n2;
    }

    public void setN2(int[] n2) {
        this.n2 = n2;
    }

    public String getOpc() {
        return opc;
    }

    public void setOpc(String opc) {
        this.opc = opc;
    }
}
