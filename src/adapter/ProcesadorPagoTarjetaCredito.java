package adapter;

public class ProcesadorPagoTarjetaCredito implements ProcesadorPago {
    @Override
    public void pagar(double monto) {
        System.out.println("Pago realizado con Tarjeta de Crédito: PEN " + monto);
    }
}