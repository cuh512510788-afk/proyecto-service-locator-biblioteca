package mx.com.cuh.biblioteca.servicios;

/**
 * Implementación concreta 2: Servicio de notificaciones por Mensajería SMS.
 */
public class ServicioNotificacionSms implements ServicioNotificacion {
    private final String operadorMovil;

    public ServicioNotificacionSms(String operadorMovil) {
        this.operadorMovil = operadorMovil;
    }

    @Override
    public String obtenerNombreProveedor() {
        return "Pasarela SMS (" + operadorMovil + ")";
    }

    @Override
    public void enviarAviso(String destinatario, String asunto, String mensaje) {
        System.out.println("   [SMS -> " + operadorMovil + "]");
        System.out.println("   * Teléfono:     " + destinatario);
        System.out.println("   * Mensaje SMS:  [" + asunto + "] " + mensaje);
    }
}
