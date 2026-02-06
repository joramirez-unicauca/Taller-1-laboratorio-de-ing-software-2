/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import figuras_geometricas.circulo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ramir
 */
public class circuloTest {
    
    public circuloTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

@Test
    public void testAreaCirculo() {
        circulo c = new circulo(1);

        double resultado = c.calcularArea();
        double esperado = Math.PI * 1 * 1;

        assertEquals(esperado, resultado, 0.0001);
    }

    @Test
    public void testPerimetroCirculo() {
        circulo c = new circulo(1);

        double resultado = c.calcularPerimetro();
        double esperado = 2 * Math.PI * 1;

        assertEquals(esperado, resultado, 0.0001);
    }
}
