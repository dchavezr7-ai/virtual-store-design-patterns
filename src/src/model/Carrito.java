package model;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private List<Producto> articulos;

    public Carrito() {
        this.articulos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        this.articulos.add(producto);
    }

    public List<Producto> getArticulos() {
        return articulos;
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto producto : articulos) {
            total += producto.getPrecio();
        }
        return total;
    }
}