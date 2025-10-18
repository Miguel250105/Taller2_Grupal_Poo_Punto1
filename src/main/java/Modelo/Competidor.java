/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Competidor {

    private String nombre;
    private int edad;
    private String pais;
    private int rankingMundial;
    private double estatura;
    private double peso;
    private int puntos;

    public Competidor(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso) {
        
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
        this.puntos = 0;
    }

    public String getNombre() { 
        return nombre; 
    }
    public int getEdad() { 
        return edad; 
    }
    public String getPais() { 
        return pais; 
    }
    public int getRankingMundial() { 
        return rankingMundial; 
    }
    public double getEstatura() { 
        return estatura; 
    }
    public double getPeso() { 
        return peso; 
    }
    public int getPuntos() { 
        return puntos; 
    }

    public void setPuntos(int puntos) { 
        this.puntos = puntos; 
    }

    public void actualizarRanking(int puntosObtenidos) {
        
        this.puntos += puntosObtenidos;
        this.rankingMundial -= puntosObtenidos / 10; 
        
        if (this.rankingMundial < 1) {
            
            this.rankingMundial = 1;
        }
    }

    public void actualizarRanking() {
        actualizarRanking(this.puntos);
    }

    public String obtenerDatos(boolean mostrarRanking) {
        
        String info = "Nombre: " + nombre + ", Edad: " + edad + ", Pais: " + pais;
        
        if (mostrarRanking) {
            info += ", Ranking: " + rankingMundial + ", Puntos: " + puntos;
        }
        return info;
    }

    @Override
    public String toString() {
        return "Competidor: " + obtenerDatos(true);
    }    
}
