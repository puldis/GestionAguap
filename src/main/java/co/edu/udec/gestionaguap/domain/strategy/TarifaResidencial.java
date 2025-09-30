/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.strategy;


/**
 *
 * @author carlo
 */
public class TarifaResidencial implements CalculoTarifaStrategy {
    public double calcular (double consumoMetrosCubicos, double consumoMerosCubicos){
        return consumoMerosCubicos *1.5;
    }
    
}
