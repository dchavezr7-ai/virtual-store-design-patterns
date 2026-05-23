package observer;

public class ObservadorNotificacionEmail implements ObservadorOrden {
    @Override
    public void actualizar(String mensaje) {
        System.out.println("Enviando correo al cliente... [Detalle: " + mensaje + "]");
    }
}