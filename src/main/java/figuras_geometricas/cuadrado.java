/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package figuras_geometricas;

/**
 *
 * @author IngSis
 */
public class cuadrado extends figura{
    
    private final float lado;

    public cuadrado(float lado) {
        this.lado = lado;
    }
    
    

    @Override
    public double calcularArea() {
        return Math.pow(lado, 2);
    }

    @Override
    public double calcularPerimetro() {
        return 4*lado;
    }
    
}
