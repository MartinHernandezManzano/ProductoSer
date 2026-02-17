import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String archivo = "productos.dat";

        // 1. Crear lista de productos
        List<Producto> productos = Arrays.asList(
                new Producto("Portátil", 800, 5),
                new Producto("Ratón", 25, 20),
                new Producto("Teclado", 45, 15),
                new Producto("Monitor", 300, 7),
                new Producto("Impresora", 150, 3)
        );

        // 2. Guardar en archivo binario
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(productos);
            System.out.println("Productos guardados en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }

        // 3. Leer y filtrar por precio
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            List<Producto> productosLeidos = (List<Producto>) ois.readObject();

            System.out.print("\n Introduce el precio mínimo: ");
            int precioMinimo = sc.nextInt();

            System.out.println("\nProductos con precio > " + precioMinimo + " €:");
            boolean hayProductos = false;
            for (Producto p : productosLeidos) {
                if (p.getPrecio() > precioMinimo) {
                    System.out.println(p);
                    hayProductos = true;
                }
            }

            if (!hayProductos) {
                System.out.println("No hay productos con precio superior a " + precioMinimo + " €.");
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }

        sc.close();
    }
}