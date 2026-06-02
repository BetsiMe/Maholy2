/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.rapido2;

/**
 *
 * @author Admin
 */
public class Rapido2 {

    public static void main(String[] args) {
        
       Vehiculos carro = new Carro();
        Vehiculos moto = new Moto();
        Vehiculos avion = new Avion();

        carro.transportar();
        
        System.out.println(carro.calcularDistancia( 60 ) + "km/h");
        
        moto.transportar();
        
        System.out.println(moto.calcularDistancia( 90, 4 ) + "km/h");
        
        avion.transportar();
        
        System.out.println(avion.calcularDistancia(200, 2, 0.5) + "km/h");
    }
}


