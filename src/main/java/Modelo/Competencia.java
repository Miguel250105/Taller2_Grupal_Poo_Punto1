/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Competencia {
 
    private String nombreEvento;
    private List<Equipo> equipos;

    public Competencia(String nombreEvento) {
        
        this.nombreEvento = nombreEvento;
        this.equipos = new ArrayList<>();
    }

    public String getNombreEvento() {
        return nombreEvento;
    }

    public void agregarEquipo(Equipo e) {
        
        equipos.add(e);
    }

    public String generarReporte() {
        
        String reporte = "";
        
        for (Equipo e : equipos) {
            
            reporte += e.obtenerDatosEquipo() + "\n"; 
        }
        return reporte;
    }
}
