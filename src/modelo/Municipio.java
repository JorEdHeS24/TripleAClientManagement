package modelo;

/**
 *
 * @author JEHS-PCX
 */
public class Municipio{
    
    private int IdMunicipio;
    private String Nombre;
    private int CodigoDane;

    public Municipio(int IdMunicipio, String Nombre, int CodigoDane) {
        this.IdMunicipio = IdMunicipio;
        this.Nombre = Nombre;
        this.CodigoDane = CodigoDane;
    }
    
   
    public int getIdMunicipio() {
        return IdMunicipio;
    }

    public void setIdMunicipio(int IdMunicipio) {
        this.IdMunicipio = IdMunicipio;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getCodigoDane() {
        return CodigoDane;
    }

    public void setCodigoDane(int CodigoDane) {
        this.CodigoDane = CodigoDane;
    }
    

    @Override
    public String toString() {
        return Nombre;
    }
      
}
    

    

    