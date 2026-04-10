package Cidade;

public class HabitanteCTR {
      HabitanteDAO habitantesDAO = new HabitanteDAO();

    public String calcularPessoas(HabitantesDTO habitantesDTO) {
        return habitantesDAO.calcularPessoas(habitantesDTO);
    } //fecha o metodo

    public String Imprimir(HabitantesDTO habitantesDTO) {
        return habitantesDAO.Imprimir(habitantesDTO);
    } //fecha metodo
} //fecha calsse
