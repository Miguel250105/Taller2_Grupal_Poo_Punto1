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


public class CompetidorTestUnitario {
    
@Test
    public void testActualizarRankingConPuntos() {
        Competidor c = new Competidor("Andres", 25, "Colombia", 10, 1.75, 70);
        c.actualizarRanking(50);

        // según la lógica del método: puntos = 50, ranking = 5
        assertEquals(50, c.getPuntos());
        assertEquals(5, c.getRankingMundial());
    }

    @Test
    public void testActualizarRankingNoBajaDeUno() {
        Competidor c = new Competidor("Santiago", 23, "Colombia", 3, 1.80, 72);
        c.actualizarRanking(50);

        // el ranking nunca puede ser menor que 1
        assertEquals(1, c.getRankingMundial());
    }

    @Test
    public void testToStringIncluyeDatos() {
        Competidor c = new Competidor("Noah", 24, "Alemania", 6, 1.78, 68);
        String texto = c.toString();

        // el texto debe contener los datos principales
        assertTrue(texto.contains("Nombre: Noah"));
        assertTrue(texto.contains("Ranking: 6"));
        assertTrue(texto.contains("Puntos: 0"));
    }
    
}
