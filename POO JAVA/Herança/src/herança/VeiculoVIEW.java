package herança;
import javax.swing.JOptionPane;

public class VeiculoVIEW {

 
    public static void main(String[] args) {
      
        try
        {
        CarroDTO carroDTO = new CarroDTO();
        CarroCTR carroCTR = new CarroCTR();
        
        carroDTO.setPlaca(JOptionPane.showInputDialog("Informe a Placa do carro"));
        carroDTO.setCor(JOptionPane.showInputDialog("Informe a Cor do carro"));
        carroDTO.setPotencia(Integer.parseInt(JOptionPane.showInputDialog("Informe a Potência do carro")));
        carroDTO.setQtd_portas(Integer.parseInt(JOptionPane.showInputDialog("Informe as Portas")));
        
        JOptionPane.showMessageDialog(null, carroCTR.imprimiDadosCarro(carroDTO));
        
        MotoDTO MotoDTO = new MotoDTO();
        MotoCTR MotoCTR = new MotoCTR();
        
        MotoDTO.setPlaca(JOptionPane.showInputDialog("Informe a Placa da moto"));
        MotoDTO.setCor(JOptionPane.showInputDialog("Informe a Cor da moto"));
        MotoDTO.setCilindrada(Integer.parseInt(JOptionPane.showInputDialog("Informe a Cilindrada da moto")));
        MotoDTO.setTipo_motor(Integer.parseInt(JOptionPane.showInputDialog("2T / 4T")));
        
        JOptionPane.showMessageDialog(null, MotoCTR.imprimiDadosMoto(MotoDTO));
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Erro 001");
        }
    }
    
}
