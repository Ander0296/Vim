import java.util.ArrayList;

public class Cliente {
    private String nombre;
    private ArrayList<Producto> carrito;

    public Cliente(String nombre) {
        this.nombre = nombre;
        this.carrito = new ArrayList<Producto>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregar(Producto producto) {
        if (producto.hayStock()) {
            producto.vender();
            carrito.add(producto);
        }
    }

    public double total() {
        double suma = 0;
        for (Producto producto : carrito) {
            suma = suma + producto.precioFinal();
        }
        return suma;
    }

    public int cantidad() {
        return carrito.size();
    }
}
