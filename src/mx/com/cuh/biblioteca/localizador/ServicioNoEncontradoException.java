package mx.com.cuh.biblioteca.localizador;

import java.util.Set;

/**
 * Excepción de dominio que garantiza un comportamiento explícito y controlado
 * cuando un consumidor solicita una clave inexistente en el Service Locator.
 */
public class ServicioNoEncontradoException extends RuntimeException {
    private final String claveSolicitada;
    private final Set<String> clavesDisponibles;

    public ServicioNoEncontradoException(String claveSolicitada, Set<String> clavesDisponibles) {
        super("No existe ningún servicio registrado bajo la clave '" + claveSolicitada
                + "'. Claves disponibles actualmente: " + clavesDisponibles);
        this.claveSolicitada = claveSolicitada;
        this.clavesDisponibles = Set.copyOf(clavesDisponibles);
    }

    public String getClaveSolicitada() {
        return claveSolicitada;
    }

    public Set<String> getClavesDisponibles() {
        return clavesDisponibles;
    }
}
