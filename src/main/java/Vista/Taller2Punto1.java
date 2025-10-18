/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import Modelo.*; //Importar todo el paquete Modelo

public class Taller2Punto1 {

    public static void main(String[] args) {
        
        Competencia competencia = new Competencia("Mundial de Ciclismo de Pista");
        Velodromo velodromo = new Velodromo("Alcides Nieto Patino", "Cali - Colombia", 7650);
    
        
        Equipo equipo1 = new Equipo("GW Erco Shimano", "Colombia");
        Equipo equipo2 = new Equipo("Lotto Kern-Haus PSD Bank Team", "Alemania");

     
        CompetidorNacional c1 = new CompetidorNacional("Andres Arias", 25, "Colombia", 15, 1.75, 70, "FCC");
        CompetidorNacional c2 = new CompetidorNacional("Santiago Bedoya", 23, "Colombia", 20, 1.73, 68, "FCC");
        CompetidorExtranjero c3 = new CompetidorExtranjero("Noah Schneider", 24, "Alemania", 10, 1.80, 72, "BDR");
        CompetidorExtranjero c4 = new CompetidorExtranjero("Johann Wolf", 22, "Alemania", 1, 1.82, 75, "BDR");
      
        equipo1.agregarCompetidor(c1);
        equipo1.agregarCompetidor(c2);
        equipo2.agregarCompetidor(c3);
        equipo2.agregarCompetidor(c4);
 
        competencia.agregarEquipo(equipo1);
        competencia.agregarEquipo(equipo2);

        
        c1.actualizarRanking(50);
        c2.actualizarRanking(30);
        c3.actualizarRanking(40);
        c4.actualizarRanking(60);
    
        System.out.println(competencia.getNombreEvento());
        System.out.println(velodromo.toString());
        System.out.println(competencia.generarReporte());
    }
}
