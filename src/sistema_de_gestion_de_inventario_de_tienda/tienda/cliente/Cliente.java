package sistema_de_gestion_de_inventario_de_tienda.tienda.cliente;

public class Cliente {
    private String idCliente; // Identificador único del cliente
    private String nombreCliente; // Nombre completo del cliente
    private String correoCliente; // Correo electrónico del cliente
    private String telefonoCliente; // Teléfono del cliente
    private String direccionCliente; // Dirección del cliente

    // Constructor para inicializar los atributos
    public Cliente(String idCliente, String nombreCliente, String correoCliente, String telefonoCliente, String direccionCliente) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.correoCliente = correoCliente;
        this.telefonoCliente = telefonoCliente;
        this.direccionCliente = direccionCliente;
    }

    // Métodos getters y setters para acceder y modificar los atributos

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getCorreoCliente() {
        return correoCliente;
    }

    public void setCorreoCliente(String correoCliente) {
        this.correoCliente = correoCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }
}
