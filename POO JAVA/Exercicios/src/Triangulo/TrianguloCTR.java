package Triangulo;


public class TrianguloCTR {
    
    TrianguloDAO trianguloDAO = new TrianguloDAO();
    
    
    public String classificarTriangulo(TrianguloDTO trianguloDTO)
    {
        return trianguloDAO.classificarTriangulo(trianguloDTO);
    }
}
