/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuras_geometricas;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author IngSis
 */
public class principal {
    
    public static void main(String[] args) {
        figura fig1=new circulo(1);
        figura fig2=new cuadrado(2.3f);
        figura fig3=new triangulo(4.2f, 4.5f);
        
        
        List<figura> figuras = new ArrayList<>();
        
        figuras.add(fig1);
        figuras.add(fig2);
        figuras.add(fig3);
        
        for (figura fig : figuras) {
            System.out.println("Area: "+ fig.calcularArea());
            System.out.println("Perimetro: "+ fig.calcularPerimetro());
            System.out.println("-------------------------------------");
        }
    }
    
}
