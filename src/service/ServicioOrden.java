package service;

import adapter.ProcesadorPago;
import model.Carrito;
import observer.ObservadorOrden;
import strategy.EstrategiaDescuento;

import java.util.ArrayList;
import java.util.List;

public class ServicioOrden {
    private List<ObservadorOrden> observadores;
    private EstrategiaDescuento estrategiaDescuento;
    private ProcesadorPago procesadorPago;

    public ServicioOrden() {
        this.observadores = new ArrayList<>();
    }

    // Métodos para el patrón Observer (Suscribir y notificar)
    public void registrarObservador(ObservadorOrden observador) {
        this.observadores.add(observador);
    }

    public void notificarObservadores(String mensaje) {
        for (ObservadorOrden observador : observadores) {
            observador.actualizar(mensaje);
        }
    }

    // Métodos para cambiar las estrategias de descuento y pago dinámicamente
    public void setEstrategiaDescuento(EstrategiaDescuento estrategiaDescuento) {
        this.estrategiaDescuento = estrategiaDescuento;
    }

    public void setProcesadorPago(ProcesadorPago procesadorPago) {
        this.procesadorPago = procesadorPago;
    }

    // Flujo principal de la compra
    public void procesarCompra(Carrito carrito) {
        double totalBruto = carrito.calcularTotal();

        // 1. Aplicar estrategia de descuento
        double totalConDescuento = estrategiaDescuento.aplicarDescuento(totalBruto);

        System.out.println("--- PROCESANDO ORDEN ---");
        System.out.println("Total bruto en carrito: PEN " + totalBruto);
        System.out.println("Total con descuento aplicado: PEN " + totalConDescuento);

        // 2. Ejecutar el pago mediante el Adapter / Procesador
        procesadorPago.pagar(totalConDescuento);
        System.out.println("Compra confirmada por S/ " + totalConDescuento);

        // 3. Notificar de forma automática a todos los observadores
        String detalleNotificacion = "Orden procesada exitosamente por un monto de PEN " + totalConDescuento;
        notificarObservadores(detalleNotificacion);
        System.out.println("-------------------------");
    }
}