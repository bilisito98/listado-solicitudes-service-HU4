package co.com.crediya.solicitudes.domain.model.gateway;

import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * Gateway de acceso a Solicitudes en la capa de dominio.
 * Extiende del puerto de repositorio para mantener la coherencia
 * con la arquitectura hexagonal.
 */
public interface SolicitudGateway extends SolicitudRepositoryPort {

    Mono<Solicitud> save(Solicitud s);

    Flux<Solicitud> findAll();

    Mono<Long> countByEstados(List<String> estados);

    Flux<Solicitud> findByEstadosPaged(List<String> estados, int page, int size);
}
