package app;

import model.Direccion;
import model.Persona;
import model.Trabajadores;

/**
 *
 * @author NICO
 */
public class Main {

    public static void main(String[] args) {
   
        Direccion Dr1 = new Direccion("El Alamo 1223", "El Alamo", "Los Lagos");
        Direccion Dr2 = new Direccion("El faro 2518", "Lenga", "Los Lagos");
        
        Persona cliente = new Persona("1903345-k", "Meliza Canales", Dr1);
        
     
         Trabajadores guia = new Trabajadores("Guia De Ciudad", "1008214-5", "Juaquin Ramires", Dr1);
         Trabajadores administrativo = new Trabajadores("Organizadora de Rutas", "12033624-k", "Luisa Melina", Dr1);

        
        System.out.println("SISTEMA LLANQUIHUE TOUR");
        
        System.out.println(cliente.toString());
        System.out.println(guia.toString());
        System.out.println(administrativo.toString());
    }
}


    
        
    

