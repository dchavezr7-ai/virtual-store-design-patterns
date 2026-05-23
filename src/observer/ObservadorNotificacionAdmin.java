package observer;

public class ObservadorNotificacionAdmin implements ObservadorOrden {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("Notificando al administrador... [Alerta de Venta]");
    }
}