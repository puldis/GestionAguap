/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.model;

/**
 *
 * @author carlo
 */
public class Factura {
    private final  FacturaId  id;
    private final  Cliente cliente;
    private final String periodo;
    private final  double consumototal;
    private final  double montoPagar;
    private EstadoFactura estado;
    
    
    
    
    public Facatura(facturaId Id,Cliente cliente, String periodo,
                   double consumoTotal, double montoPagar, EstadoFactura estado ){
        if (consumoTotal < 0)
            throw new FacturaException(" consumo total no puede ser negativo");
        if (montoPagar < 0)
            throw new FacturaException(" cantidad no puede ser negativo");
        
        
        this.id = id ;
        this.cliente = cliente;
        this.periodo= periodo ;
        this.consumototal = consumoTotal;
        this.montoPagar = montoPagar;
        this.estado = estado;
        
        
        
    }
    
    public void  pagarFactura(){
        if(this.estado == EstadoExepction("la factura ya fuen cancelada");
        this.estado = EstadoFacatura.PAGADO;
            
    }
    
    public EstadoFactura getEstado( {return estado);}
    public double getMontoPagar(){return montoPagar;}
    
    
    
}
