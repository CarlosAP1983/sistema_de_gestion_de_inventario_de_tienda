package sistema_de_gestion_de_inventario_de_tienda;

import java.util.ArrayList;
import java.util.Scanner;
import sistema_de_gestion_de_inventario_de_tienda.tienda.cliente.Cliente;
import sistema_de_gestion_de_inventario_de_tienda.tienda.gestion.Gestion;
import sistema_de_gestion_de_inventario_de_tienda.tienda.producto.Producto;


public class Sistema_de_gestion_de_inventario_de_tienda {

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Gestion gestion=new Gestion(); //Objeto para manejar productos, clientes y ventas.
        int opcion;
        
        do {
            System.out.println("sistema de gestion de inventario");
            System.out.println("\n---MENU PRINCIPAL");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Registrar Cliente");
            System.out.println("3. Crear Venta");
            System.out.println("4. Mostrar Productos");
            System.out.println("5. Mostrar Clientes");
            System.out.println("6. Mostrar Ventas");
            System.out.println("7. Generar reportes");
            System.out.println("8. Salir");
            System.out.println("Seleccione una opcion:_ ");
            opcion=scanner.nextInt();
            
            switch (opcion){
                case 1:
                    System.out.println("Opcion 1: Registrar Producto");
                    System.out.println("Ingrese el codigo del producto: ");
                    System.out.println("Ejemplo: 00001");
                    String codigo = scanner.next();
                    scanner.nextLine(); // Limpia el buffer después de next()
                    
                    System.out.println("Ingrese el nombre del producto: ");
                    System.out.println("Ejemplo: Televisor LG 60' 4K" );
                    String nombre = scanner.nextLine();//nexline pare leer toda la linea, next no permite nombres compuestos.
                    
                    System.out.println("Ingrese el precio del producto: ");
                    System.out.println("CLP $");
                    double precio = scanner.nextDouble();
                    
                    System.out.println("Ingrese la cantidad en stock: ");
                    int cantidadStock = scanner.nextInt();
                    
                    System.out.println("Ingrese la categoria/departamento del producto: ");
                    System.out.println("Ejemplo: Tecnologia");
                    String categoria = scanner.next();
                    
                    //Crear producto
                    Producto nuevoProducto = new Producto(codigo,nombre,precio,cantidadStock,categoria);                   
                    //Registrar o guardar nuevo producto
                    gestion.registrarProducto(nuevoProducto);
                    System.out.println("Producto registrado correctamente\n Regresando al menu.");
                    break;
                    
                case 2:
                    System.out.println("Opcion 2: Registrar Cliente");
                    System.out.println("Ingrese id/rut del cliente: ");
                    String id = scanner.next();                    
                    scanner.nextLine(); // Limpia el buffer después de next()

                    System.out.println("Ingrese nombre del cliente: ");                    
                    String nombreCli = scanner.nextLine();
                    
                    System.out.println("Ingrese Correo Electronico: "); 
                    String correo = scanner.next();
                    scanner.nextLine(); // Limpia el buffer después de next()

                    System.out.println("Ingrese Fono del cliente: ");                     
                    String telefono = scanner.nextLine();
                    
                    System.out.println("Ingrese direccion del cliente: ");                    
                    String direccion = scanner.nextLine();
                    
                    //crear cliente
                    Cliente nuevoCliente = new Cliente(id,nombreCli,correo,telefono,direccion);
                    //registrar o guardar nuevo cliente
                    gestion.registrarCliente(nuevoCliente);
                    System.out.println("Cliente registrado correctamente\n Regresando al menu.");
                    break; 
                    
                case 3:
                    System.out.println("Opcion 3: Crear Venta");
                    //Generar código de venta.
                    String codigoVenta = gestion.generarCodigoVenta();
                    System.out.println("Codigo de venta: " + codigoVenta);  
                    //Seleccionar cliente.
                    Cliente cliente = null; //Puede ser null si el cliente no está registrado
                    System.out.println("¿El cliente esta registrado?");
                    System.out.println("1. Si");
                    System.out.println("2. No");
                    int opcionCliente = scanner.nextInt();
                    scanner.nextLine(); //No olvidar limpiar el buffer.
                    
                    if(opcionCliente == 1){
                        //Mostrar clientes disponibles.
                        System.out.println("Clientes registrados:");
                        for (Cliente c : gestion.getListaClientes()) {
                            System.out.println("- "+c.getId()+" "+c.getNombre());
                        }
                        //Seleccionar cliente.
                        System.out.println("Ingrese ID/Rut del Cliente: ");
                        String idCliente = scanner.nextLine();
                        for (Cliente c : gestion.getListaClientes()){
                            if (c.getId().equals(idCliente)){
                                cliente = c;
                                break;
                            }
                        }
                        if (cliente==null){
                            System.out.println("Cliente no registrado, La venta será sin cliente");
                        }
                    }
                    //Seleccionar productos.
                    ArrayList<Producto> productosSeleccionados = new ArrayList<>();
                    boolean agregarProductos = true;
                    while (agregarProductos) {
                        System.out.println("Productos disponibles:");
                        for (Producto p : gestion.getListaProductos()) {
                            System.out.println("- "+ p.getCodigo() + p.getNombre() + "(stock: " + p.getCantidadStock() +")" );
                        }
                    }
                        
                    
System.out.println();

double montoTotal;
String medioPago;
String numeroTransaccion;                
                    
                    break; 
                case 4:
                    System.out.println("Opcion 4: Mostrar Productos");
                    break; 
                case 5:
                    System.out.println("Opcion 5: Mostrar Clientes");
                    break; 
                case 6:
                    System.out.println("Opcion 6: Mostrar Ventas");
                    break; 
                case 7:
                    System.out.println("Opcion 7: Generar reportes");
                    break; 
                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion NO valida. Intentar nuevamente");
            } 
        } while (opcion !=8);
        scanner.close();
    }    
}
