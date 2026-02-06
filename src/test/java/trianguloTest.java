/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import figuras_geometricas.triangulo;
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
public class trianguloTest {
    
    public trianguloTest() {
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
    public void testAreaTriangulo() {
        triangulo t = new triangulo(4, 5);

        double resultado = t.calcularArea();
        double esperado = 10;

        assertEquals(esperado, resultado, 0.0001);
    }

    @Test
    public void testPerimetroTrianguloPorDefecto() {
        triangulo t = new triangulo(4, 5);

        double resultado = t.calcularPerimetro();
        double esperado = 0;

        assertEquals(esperado, resultado);
    }
}
