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

public class CompetidorExtranjeroTestUnitario {
    

    @Test
    public void testLicenciaExtranjeraAsignada() {
        CompetidorExtranjero c = new CompetidorExtranjero("Noah", 24, "Alemania", 6, 1.78, 68, "BDR");
        assertEquals("BDR", c.getLicenciaExtranjera());
    }

    @Test
    public void testToStringIncluyeLicencia() {
        CompetidorExtranjero c = new CompetidorExtranjero("Noah", 24, "Alemania", 6, 1.78, 68, "BDR");
        assertTrue(c.toString().contains("Licencia: BDR"));
    }   
    
}
