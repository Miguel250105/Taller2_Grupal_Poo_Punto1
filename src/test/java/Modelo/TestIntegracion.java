/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Modelo;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;


public class TestIntegracion {
    
@Test
    public void testGenerarReporteCompleto() {
        Velodromo v = new Velodromo("Alcides Nieto Patino", "Cali - Colombia", 7650);
        Competencia competencia = new Competencia("Mundial de Ciclismo de Pista");

        Equipo e1 = new Equipo("GW Erco Shimano", "Colombia");
        e1.agregarCompetidor(new CompetidorNacional("Andres Arias", 25, "Colombia", 10, 1.75, 70, "FCC"));
        e1.agregarCompetidor(new CompetidorNacional("Santiago Bedoya", 23, "Colombia", 17, 1.80, 72, "FCC"));

        Equipo e2 = new Equipo("Lotto Kern-Haus PSD Bank Team", "Alemania");
        e2.agregarCompetidor(new CompetidorExtranjero("Noah Schneider", 24, "Alemania", 6, 1.78, 68, "BDR"));
        e2.agregarCompetidor(new CompetidorExtranjero("Johann Wolf", 22, "Alemania", 1, 1.81, 73, "BDR"));

        competencia.agregarEquipo(e1);
        competencia.agregarEquipo(e2);

        String reporte = v.toString() + competencia.getNombreEvento() + "\n" + competencia.generarReporte();

        assertTrue(reporte.contains("Mundial de Ciclismo de Pista"));
        assertTrue(reporte.contains("GW Erco Shimano"));
        assertTrue(reporte.contains("Lotto Kern-Haus PSD Bank Team"));
        assertTrue(reporte.contains("Andres Arias"));
        assertTrue(reporte.contains("Noah Schneider"));
    }
    
}
