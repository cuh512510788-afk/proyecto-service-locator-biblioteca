package mx.com.cuh.biblioteca.servicios;

/**
 * Implementación concreta 1: Servicio de notificaciones por Correo Electrónico.
 */
public class ServicioNotificacionCorreo implements ServicioNotificacion {
    private final String servidorSmtp;

    public ServicioNotificacionCorreo(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    @Override
    public String obtenerNombreProveedor() {
        return "Correo Institucional (" + servidorSmtp + ")";
    }

    @Override
    public void enviarAviso(String destinatario, String asunto, String mensaje) {
        System.out.println("   [CORREO -> " + servidorSmtp + "]");
        System.out.println("   * Destinatario: " + destinatario);
        System.out.println("   * Asunto:       " + asunto);
        System.out.println("   * Contenido:    " + mensaje);
    }
}
