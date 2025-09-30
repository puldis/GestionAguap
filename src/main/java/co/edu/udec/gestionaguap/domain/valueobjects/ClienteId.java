/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.valueobjects;
import java.util.Objects;
import java.util.Objects;

/**
 *
 * @author camolano
 */
public class ClienteId {

    private String id;
    public ClienteId(String id){
        this(id);
    }

    public ClienteId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de cliente debe tener caracteristicas ");
        }
        this.id = id;
    }

    public ClienteId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getId() {
        return id;
    }
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ClienteId)) return false;
        ClienteId clienteId = (ClienteId) o;
        return Objects.equals(id, clienteId.id);
    
}
    
    public int hashCode() {
        return Objects.hash(id);
}
    
}