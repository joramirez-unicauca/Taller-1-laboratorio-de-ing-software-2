/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuras_geometricas;

/**
 *
 * @author IngSis
 */
public class circulo extends figura {
    private final float radio;

    public circulo(float radio) {
        this.radio = radio;
    }

    
    @Override
    public double calcularArea() {
        
        return Math.PI * Math.pow(radio, 2); 
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio; 
    }
    
    
}
