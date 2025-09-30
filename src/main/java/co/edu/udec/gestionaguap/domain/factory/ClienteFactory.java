/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.factory;


import   co.edu.udec.gestionaguap.domain.model.Cliente;
import   co.edu.udec.gestionaguap.domain.valueobjects.ClienteId;
import   co.edu.udec.gestionaguap.domain.enums.TipoCliente;


/**
 *
 * @author carlo
 */
public class ClienteFactory {
    
    
    
    public  static  Cliente crearCliente(String nombre , String documento , String telefono 
            , String email, String direccion, String numeroMedidor,String tipo){
        
        
        
        return new Cliente(
        new ClienteId(),
                nombre ,
                documento,
                telefono,
                email,
                direccion,
                tipo,
                numeroMedidor
 
        );
    } 
    
}
