package controlador;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import modelo.Municipio;
import java.util.Random;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template



/**
 *
 * @author JEHS-PCX
 */
public class Cmunicipios {
    
    public List<Municipio> listarMunicipios(){
        
        List<Municipio> lista = new ArrayList<>();
        List<String> listaMunicipios = Arrays.asList(
            "Baranoa", 
            "Barranquilla", 
            "Campo de la Cruz", 
            "Candelaria", 
            "Galapa", 
            "Juan de Acosta", 
            "Luruaco", 
            "Malambo", 
            "Manatí", 
            "Palmar de Varela", 
            "Piojó", 
            "Polonuevo", 
            "Ponedera", 
            "Puerto Colombia", 
            "Repelón", 
            "Sabanagrande", 
            "Sabanalarga", 
            "Santa Lucía", 
            "Santo Tomás", 
            "Soledad", 
            "Suan", 
            "Tubará", 
            "Usiacurí"
        );
        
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
