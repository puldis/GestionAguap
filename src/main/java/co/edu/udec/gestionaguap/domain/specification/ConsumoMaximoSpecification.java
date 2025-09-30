/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.specification;

import co.edu.udec.gestionaguap.domain.model.Consumo;
import co.edu.udec.gestionaguap.domain.specification.ConsumoMaximoSpecification;

/**
 *
 * @author carlo
 */
public class ConsumoMaximoSpecification {
    private final double limite;
    
    
    public ConsumoMaximoSpecification(double limite){
        this.limite = limite ;
    }
    
    public boolean esValido(Consumo consumo){
        return consumo.getCantidadMetrosCubicos() <= limite;
        
    }
    
}
