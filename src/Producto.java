import java.io.Serializable;

public class Producto implements Serializable {
    private String nombre;
    private int precio;
    private int cantidad;

    //getters, setters, constructor y toString

    public Producto(String nombre, int precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return String.format("%-15s | Precio: %4d € | Stock: %3d", nombre, precio, cantidad);
    }
}
