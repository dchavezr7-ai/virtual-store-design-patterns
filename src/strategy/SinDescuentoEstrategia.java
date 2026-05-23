package strategy;

public class SinDescuentoEstrategia implements EstrategiaDescuento {
    @Override
    public double aplicarDescuento(double total) {
        return total;
    }
}