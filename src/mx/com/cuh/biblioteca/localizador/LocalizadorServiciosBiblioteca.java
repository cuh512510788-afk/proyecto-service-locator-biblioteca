package mx.com.cuh.biblioteca.localizador;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mx.com.cuh.biblioteca.servicios.ServicioNotificacion;

/**
 * Patrón Service Locator:
 * Mantiene un registro central de servicios indexados por clave lógica
 * y los entrega a los consumidores a través de la interfaz ServicioNotificacion.
 */
public class LocalizadorServiciosBiblioteca {
    private final Map<String, ServicioNotificacion> registroServicios = new ConcurrentHashMap<>();

    /**
     * Registra o actualiza un servicio bajo una clave normalizada en mayúsculas.
     */
    public void registrarServicio(String clave, ServicioNotificacion servicio) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave de registro del servicio no puede estar vacía.");
        }
        if (servicio == null) {
            throw new IllegalArgumentException("La instancia del servicio a registrar no puede ser nula.");
        }
        String claveNormalizada = clave.trim().toUpperCase();
        registroServicios.put(claveNormalizada, servicio);
        System.out.println("[Registro Central] Servicio registrado -> Clave: '" + claveNormalizada
                + "' | Proveedor: " + servicio.obtenerNombreProveedor());
    }

    /**
     * Recupera un servicio por su clave. Si la clave no existe, lanza
     * ServicioNoEncontradoException de forma explícita y controlada.
     */
    public ServicioNotificacion obtenerServicio(String clave) {
        if (clave == null || clave.isBlank()) {
            throw new ServicioNoEncontradoException(String.valueOf(clave), obtenerClavesRegistradas());
        }
        String claveNormalizada = clave.trim().toUpperCase();
        ServicioNotificacion servicio = registroServicios.get(claveNormalizada);
        if (servicio == null) {
            throw new ServicioNoEncontradoException(claveNormalizada, obtenerClavesRegistradas());
        }
        return servicio;
    }

    public boolean existeServicio(String clave) {
        if (clave == null || clave.isBlank()) {
            return false;
        }
        return registroServicios.containsKey(clave.trim().toUpperCase());
    }

    public Set<String> obtenerClavesRegistradas() {
        return Collections.unmodifiableSet(registroServicios.keySet());
    }
}
