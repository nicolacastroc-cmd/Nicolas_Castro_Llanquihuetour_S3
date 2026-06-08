/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author NICO
 */
public class Direccion {
        private String calle;
        private String cuidad;
        private String region;

    public Direccion(String calle, String cuidad, String region) {
        this.calle = calle;
        this.cuidad = cuidad;
        this.region = region;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCuidad() {
        return cuidad;
    }

    public void setCuidad(String cuidad) {
        this.cuidad = cuidad;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "Direccion{"
                + "" + "calle=" + calle + ", cuidad=" + cuidad + ", region=" + region + '}';
    }
        
    
}
