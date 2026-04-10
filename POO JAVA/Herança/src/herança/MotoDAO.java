package herança;


public class MotoDAO extends VeiculoDAO{
    
    public String imprimiDadosMoto(MotoDTO motoDTO){
        
    return imprimiDadosVeiculo(motoDTO) +
    "\nA Cilindrada é: " + motoDTO.getCilindrada() +
    "\nO tipo de motor é: " + motoDTO.getTipo_motor();
    }
    
}
