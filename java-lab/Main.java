public class Main {
    public static void main(String[] args) {
        Tienda tienda = new Tienda("La Esquina");
        tienda.agregarAlCatalogo(new Producto("Teclado", 120.0, 3));
        tienda.agregarAlCatalogo(new Producto("Mouse", 45.0, 0));
        tienda.agregarAlCatalogo(new ProductoDigital("Curso de Vim", 80.0, 25));

        tienda.mostrarCatalogo();

        Cliente ana = new Cliente("Ana");
        ana.agregar(tienda.buscar("Teclado"));
        ana.agregar(tienda.buscar("Mouse"));
        ana.agregar(tienda.buscar("Curso de Vim"));

        System.out.println(ana.getNombre() + " lleva " + ana.cantidad() + " productos");
        System.out.println("Total: $" + ana.total());
    }
}
