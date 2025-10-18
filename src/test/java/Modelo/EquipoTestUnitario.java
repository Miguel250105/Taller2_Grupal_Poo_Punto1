/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Modelo;

import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;


public class EquipoTestUnitario {
    

    @Test
    public void testAgregarCompetidor() {
        Equipo e = new Equipo("GW Erco Shimano", "Colombia");
        Competidor c = new CompetidorNacional("Andres", 25, "Colombia", 10, 1.75, 70, "FCC");

        e.agregarCompetidor(c);
        assertEquals(1, e.getCompetidores().size());
    }

    @Test
    public void testObtenerDatosEquipo() {
        Equipo e = new Equipo("GW Erco Shimano", "Colombia");
        e.agregarCompetidor(new CompetidorNacional("Santiago", 23, "Colombia", 17, 1.78, 68, "FCC"));
        String datos = e.obtenerDatosEquipo();
        assertTrue(datos.contains("GW Erco Shimano"));
        assertTrue(datos.contains("Santiago"));
    }
}
