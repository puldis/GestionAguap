/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.model;

/**
 *
 * @author carlo
 */
public class RedDistribucion {
    private final RedId id;
    private  String Ubicacion ;
    private double  capacidadlitroporsegundo;
    private String zonasAbastecidas;
    private EstadoRed estado;
    private localDate fechaUltimaInspeccion;
    
    
    
    public RedDistribucion(RedId  id , String ubicacion , double capacidadlitrosporsegundo, 
            String zonasAbastecidas, EstadoRed estado ,localDate fechaUltimaInspeccion){
        
        
        
        if(capacidadlitrosporsegundo <=0)
            throw new RedDistribucionExepcion("la capacidad debe ser mayor  a 0");
        this.id = id;
        this.Ubicacion = ubicacion;
        this.capacidadlitroporsegundo = capacidadlitroporsegundo;
        this.zonasAbastecidas = fechaUltimaInspeccion;
        
    }
    
    public void actualizarestado(EstadoRed nuevo estado){
        if  (nuevoEstado == null)
            throw new RedDistribucionException("esta no debe ser nuelo");
        this.estado = nuevoEstado;
        
                
                 
        
    }
    
    public RedId getId() {return id}
    public EstadoRed getEstado(){ return estado;}
    
    
}
