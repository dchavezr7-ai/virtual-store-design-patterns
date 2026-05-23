import adapter.PayPalAdapter;
import adapter.ProcesadorPagoTarjetaCredito;
import adapter.ServicioPayPalExterno;
import model.Carrito;
import model.Producto;
import observer.ObservadorInventario;
import observer.ObservadorNotificacionAdmin;
import observer.ObservadorNotificacionEmail;
import service.ServicioOrden;
import strategy.DescuentoPorcentajeEstrategia;
import strategy.SinDescuentoEstrategia;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciar el servicio de órdenes y registrar los observadores automáticos
        ServicioOrden servicioOrden = new ServicioOrden();
        servicioOrden.registrarObservador(new ObservadorNotificacionEmail());
        servicioOrden.registrarObservador(new ObservadorInventario());
        servicioOrden.registrarObservador(new ObservadorNotificacionAdmin());

        // 2. Crear productos disponibles
        Producto laptop = new Producto("Laptop Asus AI", 3500.00);
        Producto mouse = new Producto("Mouse Logi Tech", 150.00);
        Producto teclado = new Producto("Teclado Mecánico", 350.00);

        // 3. Simular una primera compra usando PayPal + Descuento del 10%
        System.out.println("=== SIMULACIÓN DE COMPRA 1 (PayPal + 10% Descuento) ===");
        Carrito carrito1 = new Carrito();
        carrito1.agregarProducto(laptop);
        carrito1.agregarProducto(mouse);

        // Configurar estrategias para la Orden 1
        servicioOrden.setEstrategiaDescuento(new DescuentoPorcentajeEstrategia(0.10)); // 10%

        // Usamos el Adapter para poder pagar con el servicio externo de PayPal
        ServicioPayPalExterno paypalNativo = new ServicioPayPalExterno();
        servicioOrden.setProcesadorPago(new PayPalAdapter(paypalNativo));

        // Ejecutar compra
        servicioOrden.procesarCompra(carrito1);


        // 4. Simular una segunda compra usando Tarjeta de Crédito Nativa + Sin Descuento
        System.out.println("\n=== SIMULACIÓN DE COMPRA 2 (Tarjeta Crédito + Sin Descuento) ===");
        Carrito carrito2 = new Carrito();
        carrito2.agregarProducto(teclado);

        // Configurar estrategias para la Orden 2
        servicioOrden.setEstrategiaDescuento(new SinDescuentoEstrategia());
        servicioOrden.setProcesadorPago(new ProcesadorPagoTarjetaCredito());

        // Ejecutar compra
        servicioOrden.procesarCompra(carrito2);
    }
}