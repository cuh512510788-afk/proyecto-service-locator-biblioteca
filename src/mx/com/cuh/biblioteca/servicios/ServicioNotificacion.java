package mx.com.cuh.biblioteca.servicios;

/**
 * Interfaz de Servicio del patrón Service Locator:
 * Define el contrato común mediante el cual los consumidores utilizan
 * los servicios recuperados sin conocer sus implementaciones concretas.
 */
public interface ServicioNotificacion {
    String obtenerNombreProveedor();

    void enviarAviso(String destinatario, String asunto, String mensaje);
}
