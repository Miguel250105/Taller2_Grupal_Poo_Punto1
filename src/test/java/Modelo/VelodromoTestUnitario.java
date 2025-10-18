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

public class VelodromoTestUnitario {
    
  @Test
    public void testToStringFormatoCorrecto() {
        Velodromo v = new Velodromo("Alcides Nieto Patino", "Cali - Colombia", 7650);
        String texto = v.toString();
        assertTrue(texto.contains("Velodromo: Alcides Nieto Patino"));
        assertTrue(texto.contains("Capacidad: 7650"));
    }    
}
