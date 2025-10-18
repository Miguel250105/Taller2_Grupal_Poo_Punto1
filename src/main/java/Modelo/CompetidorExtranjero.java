/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class CompetidorExtranjero extends Competidor{

 private String licenciaExtranjera;

    public CompetidorExtranjero(String nombre, int edad, String pais, int rankingMundial, 
        double estatura, double peso, String licenciaExtranjera) {
        
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.licenciaExtranjera = licenciaExtranjera;
    }

    public String getLicenciaExtranjera() {
        return licenciaExtranjera;
    }

    public void setLicenciaExtranjera(String licenciaExtranjera) {
        this.licenciaExtranjera = licenciaExtranjera;
    }

    @Override
    public String toString() {
        return super.toString() + ", Licencia: " + licenciaExtranjera;
    }    
}
