package strategy;

public class DescuentoPorcentajeEstrategia implements EstrategiaDescuento {
    private double porcentaje;

    public DescuentoPorcentajeEstrategia(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicarDescuento(double total) {
        return total - (total * porcentaje);
    }
}