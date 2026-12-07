package mx.com.cuh.biblioteca;

import mx.com.cuh.biblioteca.consumidores.ModuloDevolucionesBiblioteca;
import mx.com.cuh.biblioteca.consumidores.ModuloPrestamosBiblioteca;
import mx.com.cuh.biblioteca.localizador.LocalizadorServiciosBiblioteca;
import mx.com.cuh.biblioteca.localizador.ServicioNoEncontradoException;
import mx.com.cuh.biblioteca.servicios.ServicioNotificacionCorreo;
import mx.com.cuh.biblioteca.servicios.ServicioNotificacionPush;
import mx.com.cuh.biblioteca.servicios.ServicioNotificacionSms;

/**
 * Demostración ejecutiva del patrón Service Locator:
 * 1. Registra servicios concretos bajo claves definidas en el registro central.
 * 2. Localiza y ejecuta servicios registrados mediante la interfaz ServicioNotificacion.
 * 3. Demuestra el comportamiento explícito y controlado ante claves inexistentes.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" DEMOSTRACIÓN DE SERVICE LOCATOR: REGISTRO DE SERVICIOS DE BIBLIOTECA");
        System.out.println("=========================================================================\n");

        // 1. Configuración y registro centralizado de servicios por clave
        LocalizadorServiciosBiblioteca localizador = new LocalizadorServiciosBiblioteca();
        localizador.registrarServicio("NOTIF_CORREO", new ServicioNotificacionCorreo("smtp.biblioteca.cuh.edu.mx"));
        localizador.registrarServicio("NOTIF_SMS", new ServicioNotificacionSms("Gateway-Telcel"));
        localizador.registrarServicio("NOTIF_PUSH", new ServicioNotificacionPush("App Biblioteca CUH"));
        System.out.println();

        ModuloPrestamosBiblioteca moduloPrestamos = new ModuloPrestamosBiblioteca(localizador);
        ModuloDevolucionesBiblioteca moduloDevoluciones = new ModuloDevolucionesBiblioteca(localizador);

        // 2. Uso exitoso de claves registradas (el consumidor no instancia clases concretas)
        moduloPrestamos.registrarYNotificarPrestamo(
                "PREST-2026-301",
                "Valeria Gómez",
                "Patrones de Diseño en Java",
                "valeria.gomez@estudiante.cuh.edu.mx",
                "NOTIF_CORREO"
        );

        moduloPrestamos.registrarYNotificarPrestamo(
                "PREST-2026-302",
                "Diego Martínez",
                "Estructuras de Datos y Algoritmos",
                "771-987-6543",
                "NOTIF_SMS"
        );

        // 3. Comportamiento explícito y controlado ante una clave inexistente (con recuperación)
        moduloDevoluciones.notificarDevolucionConRespaldo(
                "PREST-2026-290",
                "Sofía Navarro",
                "dispositivo-token-8841",
                "NOTIF_WHATSAPP",
                "NOTIF_PUSH"
        );

        // 4. Verificación directa de excepción controlada ante clave no registrada
        System.out.println(">> [Verificación Directa] Consultando clave inexistente 'NOTIF_TELEGRAM'...");
        try {
            localizador.obtenerServicio("NOTIF_TELEGRAM");
        } catch (ServicioNoEncontradoException ex) {
            System.out.println("   [Excepción Controlada Capturada] " + ex.getMessage());
        }
    }
}
