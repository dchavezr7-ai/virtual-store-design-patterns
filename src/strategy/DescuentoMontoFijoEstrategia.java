package strategy;

public class DescuentoMontoFijoEstrategia implements EstrategiaDescuento {
    private double montoARestar;

    public DescuentoMontoFijoEstrategia(double montoARestar) {
        this.montoARestar = montoARestar;
    }

    @Override
    public double aplicarDescuento(double total) {
        double resultado = total - montoARestar;
        return resultado < 0 ? 0 : resultado;
    }
}