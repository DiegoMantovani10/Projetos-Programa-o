package Media;

public class MediaCTR {
    
    MediaDAO mediaDAO = new MediaDAO();
    
    public String calcular_media(MediaDTO mediaDTO)
    {
        return mediaDAO.calcular_media(mediaDTO);
    }
    
}
