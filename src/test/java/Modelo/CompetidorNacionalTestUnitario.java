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


public class CompetidorNacionalTestUnitario {
    

    @Test
    public void testFederacionAsignadaCorrectamente() {
        CompetidorNacional c = new CompetidorNacional("Andres", 25, "Colombia", 10, 1.75, 70, "FCC");
        assertEquals("FCC", c.getFederacion());
    }

    @Test
    public void testToStringIncluyeFederacion() {
        CompetidorNacional c = new CompetidorNacional("Andres", 25, "Colombia", 10, 1.75, 70, "FCC");
        assertTrue(c.toString().contains("Federacion: FCC"));
    }   
    
}
