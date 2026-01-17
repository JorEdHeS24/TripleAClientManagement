package controlador;


import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import modelo.Municipio;
import java.util.Random;
import data.dataClass;
/*


/**
 *
 * @author JEHS-PCX
 */
public class Cmunicipios {
    
    public List<Municipio> listarMunicipios(){
        
        List<Municipio> lista = new ArrayList<>();
        
        dataClass lisMun = new dataClass();
        
        List<String> listaMunicipios = lisMun.municipiosList();
        
        for (int i = 0; i <= listaMunicipios.size(); i++) {
            String munName = listaMunicipios.get(i);
             
            int CodigoDane = 0;
            
             for (int j = 0; j < 6; j++) {                 
                    Random random = new Random();
                    CodigoDane = random.nextInt(6); 
             }
                                         
            lista.add(new Municipio(i+1, munName, CodigoDane));
        }
                 
        return lista;
    }
      
}
