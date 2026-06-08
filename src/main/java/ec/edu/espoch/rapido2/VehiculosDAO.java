/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.rapido2;

/**
 *
 * @author Admin
 */
public class VehiculosDAO implements DaoVehiculos {
    

    @Override
    public void mostrarVehiculo(Vehiculos vehiculo) {
        vehiculo.transportar();
    }

}

