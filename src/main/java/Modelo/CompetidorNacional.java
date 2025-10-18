/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class CompetidorNacional extends Competidor {

 private String federacion;

    public CompetidorNacional(String nombre, int edad, String pais, int rankingMundial, 
        double estatura, double peso, String federacion) {
        
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.federacion = federacion;
    }

    public String getFederacion() {
        return federacion;
    }

    public void setFederacion(String federacion) {
        this.federacion = federacion;
    }

    @Override
    public String toString() {
        return super.toString() + ", Federacion: " + federacion;
    }    
}
