
package herança;

public class MotoDTO extends VeiculoDTO{
    
    int cilindrada, tipo_motor;

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public int getTipo_motor() {
        return tipo_motor;
    }

    public void setTipo_motor(int tipo_motor) {
        this.tipo_motor = tipo_motor;
    }
    
}
