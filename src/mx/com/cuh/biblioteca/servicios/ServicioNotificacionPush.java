package mx.com.cuh.biblioteca.servicios;

/**
 * Implementación concreta 3: Servicio de notificaciones Push en App Móvil.
 */
public class ServicioNotificacionPush implements ServicioNotificacion {
    private final String plataformaApp;

    public ServicioNotificacionPush(String plataformaApp) {
        this.plataformaApp = plataformaApp;
    }

    @Override
    public String obtenerNombreProveedor() {
        return "Notificación Push (" + plataformaApp + ")";
    }

    @Override
    public void enviarAviso(String destinatario, String asunto, String mensaje) {
        System.out.println("   [PUSH -> " + plataformaApp + "]");
        System.out.println("   * Dispositivo:  " + destinatario);
        System.out.println("   * Alerta App:   " + asunto + " - " + mensaje);
    }
}
