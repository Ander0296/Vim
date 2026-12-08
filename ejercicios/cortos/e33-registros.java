public class Pedido {
    int total = 0;

    void sumar(int monto) {
        total += monto;
        System.out.println("total: " + total);
    }

    void restar(int monto) {
        total -= monto;
        System.out.println("total: " + total);
    }

    void vaciar() {
        total = 0;
        System.out.println();
    }
}
