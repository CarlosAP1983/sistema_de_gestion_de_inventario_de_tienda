package sistema_de_gestion_de_inventario_de_tienda.tienda.producto;

public class Producto {
    private String codigoProducto; // Identificador único del producto
    private String nombreProducto; // Nombre del producto
    private double precioProducto; // Precio del producto
    private int stockDisponible;   // Cantidad disponible en inventario
    private String categoriaProducto; // Categoría del producto
    
    public Producto(String codigoProducto, String nombreProducto, double precioProducto, int stockDisponible, String categoriaProducto) {
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.precioProducto = precioProducto;
        this.stockDisponible = stockDisponible;
        this.categoriaProducto = categoriaProducto;
    }

    // Getter y Setter para código del producto
    public String getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(String codigoProducto) {
        this.codigoProducto = codigoProducto;
    }

    // Getter y Setter para nombre del producto
    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    // Getter y Setter para precio del producto
    public double getPrecioProducto() {
        return precioProducto;
    }

    public void setPrecioProducto(double precioProducto) {
        this.precioProducto = precioProducto;
    }

    // Getter y Setter para stock disponible
    public int getStockDisponible() {
        return stockDisponible;
    }

    public void setStockDisponible(int stockDisponible) {
        this.stockDisponible = stockDisponible;
    }

    // Getter y Setter para categoría del producto
    public String getCategoriaProducto() {
        return categoriaProducto;
    }

    public void setCategoriaProducto(String categoriaProducto) {
        this.categoriaProducto = categoriaProducto;
    }
}
