package Lanchonete;


public class ProdutoDTO {
    private int numero_h, numero_c, numero_m, numero_a, numero_q, codigo;
    private double valor_total;

    public int getNumero_h() {
        return numero_h;
    }

    public void setNumero_h(int numero_h) {
        this.numero_h = numero_h;
    }

    public int getNumero_c() {
        return numero_c;
    }

    public void setNumero_c(int numero_c) {
        this.numero_c = numero_c;
    }

    public int getNumero_m() {
        return numero_m;
    }

    public void setNumero_m(int numero_m) {
        this.numero_m = numero_m;
    }

    public int getNumero_a() {
        return numero_a;
    }

    public void setNumero_a(int numero_a) {
        this.numero_a = numero_a;
    }

    public int getNumero_q() {
        return numero_q;
    }

    public void setNumero_q(int numero_q) {
        this.numero_q = numero_q;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getValor_total() {
        return valor_total;
    }

    public void setValor_total(double valor_total) {
        this.valor_total = valor_total;
    }
}
