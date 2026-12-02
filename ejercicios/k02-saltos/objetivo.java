// Compiler report (reporte del compilador):
//   Pedido.java:24: error: ';' expected
//   Pedido.java:32: error: cannot find symbol: variable descuentoo
//   Pedido.java:39: error: cannot find symbol: class List
//   Pedido.java:44: error: incompatible types: String cannot be converted to int

package tienda;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private final String cliente;
    private final ArrayList<String> productos = new ArrayList<>();
    private double total;
    private int cantidad;

    public Pedido(String cliente) {
        this.cliente = cliente;
    }

    public void agregar(String producto, double precio) {
        productos.add(producto);
        total = total + precio;
        cantidad++;
    }

    public double aplicarDescuento(double descuento) {
        if (descuento <= 0 || descuento >= 1) {
            return total;
        }
        return total - total * descuento;
    }

    public String getCliente() {
        return cliente;
    }

    public List<String> listar() {
        return productos;
    }

    public int contar() {
        int vacios = 0;
        for (String p : productos) {
            if (p.isBlank()) {
                vacios++;
            }
        }
        return cantidad - vacios;
    }
}
