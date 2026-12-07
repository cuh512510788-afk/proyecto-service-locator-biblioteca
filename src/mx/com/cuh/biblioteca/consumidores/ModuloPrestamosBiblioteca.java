package mx.com.cuh.biblioteca.consumidores;

import mx.com.cuh.biblioteca.localizador.LocalizadorServiciosBiblioteca;
import mx.com.cuh.biblioteca.servicios.ServicioNotificacion;

/**
 * Consumidor 1:
 * Localiza servicios de notificación por clave en el registro central
 * y trabaja exclusivamente mediante la interfaz ServicioNotificacion.
 */
public class ModuloPrestamosBiblioteca {
    private final LocalizadorServiciosBiblioteca localizador;

    public ModuloPrestamosBiblioteca(LocalizadorServiciosBiblioteca localizador) {
        this.localizador = localizador;
    }

    public void registrarYNotificarPrestamo(
            String folioPrestamo,
            String lector,
            String tituloLibro,
            String contactoDestino,
            String claveCanal) {
        System.out.println(">> [Módulo Préstamos] Solicitando servicio con clave '" + claveCanal + "'...");
        ServicioNotificacion servicio = localizador.obtenerServicio(claveCanal);

        String asunto = "Confirmación de Préstamo " + folioPrestamo;
        String mensaje = "Hola " + lector + ", se ha registrado el préstamo de \"" + tituloLibro + "\".";
        servicio.enviarAviso(contactoDestino, asunto, mensaje);
        System.out.println("   Estado: Notificación enviada correctamente vía " + servicio.obtenerNombreProveedor() + "\n");
    }
}
