/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.gestionaguap.domain.services;




/**
 *
 * @author carlo
 */
public class FacturacionService {
    
    public double calcularMonto(double consumoEnM3, double tarifaPorM3) {
        if (consumoEnM3 < 0) throw new IllegalArgumentException("El consumo no puede ser negativo");
        return consumoEnM3 * tarifaPorM3;
    }

    public EstadoFactura determinarEstadoFactura(double montoPagado, double montoTotal) {
        if (montoPagado >= montoTotal) return EstadoFactura.PAGADO;
        return EstadoFactura.PENDIENTE;
    }
}
    

