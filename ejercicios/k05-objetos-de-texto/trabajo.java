public class Pedido {

    private String cliente = "Sin nombre";
    private double total;

    public Pedido(String cliente, double total) {
        this.cliente = cliente;
        this.total = total;
    }

    public double calcularDescuento(double porcentaje) {

        return total * porcentaje / 100;
    }

    public String resumen() {
        return cliente;
    }
}
