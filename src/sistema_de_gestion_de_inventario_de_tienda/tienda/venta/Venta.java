package sistema_de_gestion_de_inventario_de_tienda.tienda.venta;

import java.util.ArrayList;
import sistema_de_gestion_de_inventario_de_tienda.tienda.cliente.Cliente;
import sistema_de_gestion_de_inventario_de_tienda.tienda.producto.Producto;

public class Venta {
    private String codigoVenta; // Identificador único de la venta
    private Cliente clienteVenta; // Cliente que realiza la venta
    private ArrayList<Producto> productosVendidos; // Lista de productos en la venta
    private double totalVenta; // Monto total de la venta
    private String metodoPago; // Método de pago utilizado
    private String numeroTransaccionBancaria; // Número de transacción bancaria (opcional)

    // Constructor para inicializar la venta
    public Venta(String codigoVenta, Cliente clienteVenta, ArrayList<Producto> productosVendidos, double totalVenta, String metodoPago, String numeroTransaccionBancaria) {
        this.codigoVenta = codigoVenta;
        this.clienteVenta = clienteVenta;
        this.productosVendidos = productosVendidos;
        this.totalVenta = totalVenta;
        this.metodoPago = metodoPago;
        this.numeroTransaccionBancaria = numeroTransaccionBancaria;
    }

    // Métodos getter y setter para cada atributo

    public String getCodigoVenta() {
        return codigoVenta;
    }

    public void setCodigoVenta(String codigoVenta) {
        this.codigoVenta = codigoVenta;
    }

    public Cliente getClienteVenta() {
        return clienteVenta;
    }

    public void setClienteVenta(Cliente clienteVenta) {
        this.clienteVenta = clienteVenta;
    }

    public ArrayList<Producto> getProductosVendidos() {
        return productosVendidos;
    }

    public void setProductosVendidos(ArrayList<Producto> productosVendidos) {
        this.productosVendidos = productosVendidos;
    }

    public double getTotalVenta() {
        return totalVenta;
    }

    public void setTotalVenta(double totalVenta) {
        this.totalVenta = totalVenta;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getNumeroTransaccionBancaria() {
        return numeroTransaccionBancaria;
    }

    public void setNumeroTransaccionBancaria(String numeroTransaccionBancaria) {
        this.numeroTransaccionBancaria = numeroTransaccionBancaria;
    }
}
