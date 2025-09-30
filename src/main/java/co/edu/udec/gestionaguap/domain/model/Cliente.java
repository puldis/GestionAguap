/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.model;

import co.edu.udec.gestionaguap.domain.valueobjects.ClienteId;
import co.edu.udec.gestionaguap.domain.enums.TipoCliente;

import co.edu.udec.gestionaguap.domain.exceptions.ClienteException;






/**
 *
 * @author carlo
 */
public class Cliente {
    
    private final ClienteId id = null ;
    private  String  nombre;
    private String documento;
    private String telefono;
    private String  email;
    private String direccion;
    private String  tipoCliente;
    private String numeroMedidor;
    
    public Cliente (ClienteId  id, String nombre,  String documento, String telefono,
                      String email, String direccion , TipoCliente tipo, String numeroMedidor      ) throws ClienteExeption
    {


           if (nombre == null || nombre.isBlank() ){
               throw new ClienteExeption("el nombre   no puede estar vacio ");

        }
           
           if (documento == null ||  documento.isBlank())
               throw new ClienteExeption("el documento  debe ser obligatorio");
           
        }

    public Cliente(ClienteId clienteId, String nombre, String documento, String telefono, String email, String direccion, String tipo, String numeroMedidor) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private static class ClienteExeption extends Exception {

        public ClienteExeption(String el_nombre___no_puede_estar_vacio_) {
        }
    }
        
        if (numeroMedidor == null || numeroMedidor.isBlank()){
            throw new ClienteException("el numero de medidor es oblgatorio");
            
            



        
        
        this.nombre = nombre;
        this.documento = documento ;
        this.telefono =  telefono;
        this.email = email;
        this.direccion = direccion;
        this.tipoCliente = tipoCliente;
        this.numeroMedidor= numeroMedidor;
        
  
}

      public void actualizarcontacto( String telefono, String email) throws ClienteExeption{
          if (telefono == null || telefono.isBlank())
              throw new ClienteExeption("el numero de telefono no es valido");
          this.telefono = telefono;     
          this.email = email;
          
      
      
      }
      
      
      public ClienteId getId () { return id;}
      public String getNombre() { return nombre;}
      public String getDocumento(){return documento;}
      public String getNumeroMedidor(){ return numeroMedidor;}


      
            
}
