package sistema_de_gestion_de_inventario_de_tienda.tienda.gestion;

import java.util.ArrayList;
import sistema_de_gestion_de_inventario_de_tienda.tienda.cliente.Cliente;
import sistema_de_gestion_de_inventario_de_tienda.tienda.producto.Producto;
import sistema_de_gestion_de_inventario_de_tienda.tienda.venta.Venta;

public class Gestion {
    private ArrayList<Producto> listaProductos;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Venta> listaVentas;
    private int contadorVentas;
   
    public Gestion() {
        this.listaProductos = new ArrayList<>();
        this.listaClientes = new ArrayList<>();
        this.listaVentas = new ArrayList<>();        
    }  

    public Gestion(ArrayList<Producto> listaProductos, ArrayList<Cliente> listaClientes, ArrayList<Venta> listaVentas, int contadorVentas) {
        this.listaProductos = new ArrayList<>();
        this.listaClientes = new ArrayList<>();
        this.listaVentas = new ArrayList<>();
        this.contadorVentas = contadorVentas = 1; //Inicia el contador en 1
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

    public int getContadorVentas() {
        return contadorVentas;
    }

    public void setContadorVentas(int contadorVentas) {
        this.contadorVentas = contadorVentas;
    }
    
    public void registrarProducto(Producto producto){
        listaProductos.add(producto);
    }
    
    public void registrarCliente(Cliente cliente){
        listaClientes.add(cliente);
    }    
    
    public String generarCodigoVenta(){
        return String.format("%02d", contadorVentas++); //Devuelve el código y aumenta el contador
    }
    
    public void registrarVenta(Venta venta){
        listaVentas.add(venta);
    }
}
