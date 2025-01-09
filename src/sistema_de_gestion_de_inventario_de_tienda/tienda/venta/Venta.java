/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_de_inventario_de_tienda.tienda.venta;

import java.util.ArrayList;
import sistema_de_gestion_de_inventario_de_tienda.tienda.cliente.Cliente;
import sistema_de_gestion_de_inventario_de_tienda.tienda.producto.Producto;

public class Venta {
    private String codigoVenta;
    private Cliente cliente;
    private ArrayList<Producto> productos;
    private double montoTotal;
    private String medioPago;

    public Venta(String codigoVenta, Cliente cliente, ArrayList<Producto> productos, double montoTotal, String medioPago) {
        this.codigoVenta = codigoVenta;
        this.cliente = cliente;
        this.productos = productos;
        this.montoTotal = montoTotal;
        this.medioPago = medioPago;
    }

    public String getCodigoVenta() {
        return codigoVenta;
    }

    public void setCodigoVenta(String codigoVenta) {
        this.codigoVenta = codigoVenta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }

    public String getMedioPago() {
        return medioPago;
    }

    public void setMedioPago(String medioPago) {
        this.medioPago = medioPago;
    }

    
    
}
