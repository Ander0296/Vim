public class Pedido {

    private String cliente = "Juan Perez";
    private double total;

    public Pedido(String cliente, double total, boolean urgente) {
        this.cliente = cliente;
        this.total = total;
    }

    public double calcularDescuento(double porcentaje) {
        if (porcentaje > 50) {
            System.out.println("Descuento demasiado alto: revisar");
            return 0;
        }
        return total * porcentaje / 100;
    }

    public void imprimirTodo() {
        System.out.println("Cliente: " + cliente);
        System.out.println("Total: " + total);
        System.out.println("Fecha: " + "sin fecha");
    }

    public String resumen() {
        return cliente + " - " + total;
    }
}
