package adapter;

public class ServicioPayPalExterno {
    public void hacerPago(String divisa, double monto) {
        System.out.println("Pago realizado con PayPal: " + divisa + " " + monto);
    }
}