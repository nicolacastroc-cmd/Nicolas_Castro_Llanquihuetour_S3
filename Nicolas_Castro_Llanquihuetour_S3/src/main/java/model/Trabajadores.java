/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author NICO
 */
public class Trabajadores extends Persona  {
    
    private String cargo;

    public Trabajadores(String cargo, String rut, String nombre, Direccion direccion) {
        super(rut, nombre, direccion);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public Trabajadores(String rut, String nombre, Direccion direccion) {
        super(rut, nombre, direccion);
    }

    @Override
    public String toString() {
        return super.toString ()+"Trabajadores{" + "cargo=" + cargo + '}';
    }

  
    
    
    
    
}
