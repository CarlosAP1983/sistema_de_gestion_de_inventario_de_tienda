package sistema_de_gestion_de_inventario_de_tienda;

import java.util.Scanner;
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
                    System.out.println("Producto registrado correctamente\n");
                    break;
                    
                case 2:
                    System.out.println("Opcion 2: Registrar Cliente");
                    break;                    
                case 3:
                    System.out.println("Opcion 3: Crear Venta");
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
