/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.model;

import java.time.LocalDateTime;

/**
 *
 * @author carlo
 */
public class Consumo {
    private final Consumo id;
    private final Cliente cliente;
    private final LocalDateTime fechahora;
    private final double cantidadM3;
    private final double tarifaAplicada;
    private final double costoTotal = 0;
    
    
    
    
    public Consumo(ConsumoId id, Cliente cliente , localDateTime fechahora,
            double cantidadM3,double tarifaAplicada){
        
        
        if(cantidadM3 <0)
            throw new ConsumoException("La cantidad de agua no puede ser negativa"); 
        if (tarfifaAplicada <0)
            throw new ConsumoException("la tarifa no puede ser negativa");
        
        
        this.id = id;
        this.cliente = cliente;
        this.cantidadM3 = cantidadM3;
        this.tarifaAplicada = tarifaAplicada;
        this.costoTotal = costoTotal;
        this.fechahora = fechahora;
        
        
        
    }
    
    public double getCostoTotal(){return costoTotal;}
    public Cliente getCliente(){ return cliente;}

    public double getCantidadMetrosCubicos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
 
}
