package sistema_de_gestion_de_inventario_de_tienda.tienda.gestion;

import java.util.ArrayList;
import sistema_de_gestion_de_inventario_de_tienda.tienda.cliente.Cliente;
import sistema_de_gestion_de_inventario_de_tienda.tienda.producto.Producto;
import sistema_de_gestion_de_inventario_de_tienda.tienda.venta.Venta;

public class Gestion {
    private ArrayList<Producto> productos;
    private ArrayList<Cliente> clientes;
    private ArrayList<Venta> ventas;
    private int contadorVentas;
   
    public Gestion() {
        this.productos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.ventas = new ArrayList<>();
        this.contadorVentas = 1; // Inicializamos el contador aquí
    }  

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public void setProductos(ArrayList<Producto> productos) {
        this.productos = productos;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }

    public ArrayList<Venta> getVentas() {
        return ventas;
    }

    public void setVentas(ArrayList<Venta> ventas) {
        this.ventas = ventas;
    }

    public int getContadorVentas() {
        return contadorVentas;
    }

    public void setContadorVentas(int contadorVentas) {
        this.contadorVentas = contadorVentas;
    }
    
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }
    
    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }    
    
    public String generarCodigoVenta() {
        return String.format("%02d", contadorVentas++); // Devuelve el código y aumenta el contador
    }
    
    public void agregarVenta(Venta venta) {
        ventas.add(venta);
    }
}

