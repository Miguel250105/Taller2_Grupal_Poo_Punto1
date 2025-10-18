/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class Velodromo {

 private String nombre;
    private String ubicacion;
    private int capacidadPublico;

    public Velodromo(String nombre, String ubicacion, int capacidadPublico) {
        
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidadPublico = capacidadPublico;
    }

    public String getNombre() { 
        return nombre; 
    }
    public String getUbicacion() { 
        return ubicacion; 
    }
    public int getCapacidadPublico() { 
        return capacidadPublico; 
    }

    @Override
    public String toString() {
        return "Velodromo: " + nombre + " , Ubicacion: " + ubicacion + 
        " , Capacidad: " + capacidadPublico + " personas" + "\n";
    }    
}
