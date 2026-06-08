/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.rapido2;

/**
 *
 * @author Admin
 */
public abstract class Vehiculos {
    public double calcularDistancia(double velocidad ) {
   return velocidad;
}
 public double calcularDistancia (double velocidad , double tiempo){
    return velocidad * tiempo;
}
  
 public double calcularDistancia (double velocidad , double tiempo , double eficiencia ){
    return velocidad * tiempo * eficiencia;
}
 public abstract void transportar();
}