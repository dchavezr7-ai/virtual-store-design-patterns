package adapter;

public class PayPalAdapter implements ProcesadorPago {
    private ServicioPayPalExterno servicioPayPal;

    public PayPalAdapter(ServicioPayPalExterno servicioPayPal) {
        this.servicioPayPal = servicioPayPal;
    }

    @Override
    public void pagar(double monto) {
        this.servicioPayPal.hacerPago("PEN", monto);
    }
}