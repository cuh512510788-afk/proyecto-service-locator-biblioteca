package mx.com.cuh.biblioteca.consumidores;

import mx.com.cuh.biblioteca.localizador.LocalizadorServiciosBiblioteca;
import mx.com.cuh.biblioteca.localizador.ServicioNoEncontradoException;
import mx.com.cuh.biblioteca.servicios.ServicioNotificacion;

/**
 * Consumidor 2:
 * Demuestra tanto la localización exitosa por clave como el manejo
 * explícito y controlado cuando se solicita una clave no registrada.
 */
public class ModuloDevolucionesBiblioteca {
    private final LocalizadorServiciosBiblioteca localizador;

    public ModuloDevolucionesBiblioteca(LocalizadorServiciosBiblioteca localizador) {
        this.localizador = localizador;
    }

    public void notificarDevolucionConRespaldo(
            String folioPrestamo,
            String lector,
            String contactoDestino,
            String clavePreferida,
            String claveRespaldo) {
        System.out.println(">> [Módulo Devoluciones] Intentando localizar canal preferido '" + clavePreferida + "'...");
        ServicioNotificacion servicioSeleccionado;

        try {
            servicioSeleccionado = localizador.obtenerServicio(clavePreferida);
        } catch (ServicioNoEncontradoException ex) {
            System.out.println("   [Control Explícito] " + ex.getMessage());
            System.out.println("   [Recuperación] Usando clave de respaldo '" + claveRespaldo + "'...");
            servicioSeleccionado = localizador.obtenerServicio(claveRespaldo);
        }

        String asunto = "Devolución Procesada - Folio " + folioPrestamo;
        String mensaje = "Estimado(a) " + lector + ", su devolución ha sido registrada sin adeudos.";
        servicioSeleccionado.enviarAviso(contactoDestino, asunto, mensaje);
        System.out.println("   Estado: Comprobante enviado vía " + servicioSeleccionado.obtenerNombreProveedor() + "\n");
    }
}
