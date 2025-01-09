/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_de_inventario_de_tienda.tienda.gestion;

import java.util.ArrayList;
import sistema_de_gestion_de_inventario_de_tienda.tienda.cliente.Cliente;
import sistema_de_gestion_de_inventario_de_tienda.tienda.producto.Producto;
import sistema_de_gestion_de_inventario_de_tienda.tienda.venta.Venta;

public class Gestion {
    private ArrayList<Producto> listaProductos;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Venta> listaVentas;

    public Gestion(ArrayList<Producto> listaProductos, ArrayList<Cliente> listaClientes, ArrayList<Venta> listaVentas) {
        this.listaProductos = new ArrayList<>();
        this.listaClientes = new ArrayList<>();
        this.listaVentas = new ArrayList<>();
    }

    public Gestion() {
        this.listaProductos = new ArrayList<>();
        this.listaClientes = new ArrayList<>();
        this.listaVentas = new ArrayList<>();        
    }  

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public ArrayList<Venta> getListaVentas() {
        return listaVentas;
    }

    public void setListaVentas(ArrayList<Venta> listaVentas) {
        this.listaVentas = listaVentas;
    }
    
    public void registrarProducto(Producto producto){
        listaProductos.add(producto);
    }
          
}
