/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema_de_gestion_de_inventario_de_tienda.tienda.cliente;

public class Cliente {
    private String id;
    private String nombreCli;
    private String correo;
    private String telefono;
    private String direccion;

    public Cliente(String id, String nombre, String correo, String telefono, String direccion) {
        this.id = id;
        this.nombreCli = nombreCli;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombreCli;
    }

    public void setNombre(String nombre) {
        this.nombreCli = nombreCli;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    
}
