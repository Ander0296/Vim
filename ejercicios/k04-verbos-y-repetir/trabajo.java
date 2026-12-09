import java.util.ArrayList;
import java.util.List;

public class Inventario {

    static final int MAX_STOCK = 100;
    static final int MIN_STOCK = 5;

    private int cantidad;
    private List<String> productos = new ArrayList<>();

    public Inventario(int cantidad) {
        this.cantidad = cantidad;
    }

    public void sumar(int n) {
        cantidad = cantidad + n;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void cargar() {
        String f1 = "manzana";
        String f2 = "pera";
        String f3 = "banana";
        String f4 = "naranja";
        String f5 = "uva";
        String f6 = "kiwi";
    }
}
