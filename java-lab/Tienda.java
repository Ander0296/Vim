import java.util.ArrayList;

public class Tienda {
    private String nombre;
    private ArrayList<Producto> catalogo;

    public Tienda(String nombre) {
        this.nombre = nombre;
        this.catalogo = new ArrayList<Producto>();
    }

    public void agregarAlCatalogo(Producto producto) {
        catalogo.add(producto);
    }

    public Producto buscar(String nombreBuscado) {
        for (Producto producto : catalogo) {
            if (producto.getNombre().equals(nombreBuscado)) {
                return producto;
            }
        }
        return null;
    }

    public void mostrarCatalogo() {
        System.out.println("== " + nombre + " ==");
        for (Producto producto : catalogo) {
            System.out.println(producto.etiqueta());
        }
    }
}
