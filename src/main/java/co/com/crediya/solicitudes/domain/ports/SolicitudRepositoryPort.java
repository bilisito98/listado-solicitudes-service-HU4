package co.com.crediya.solicitudes.domain.ports;

import co.com.crediya.solicitudes.domain.model.Solicitud;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface SolicitudRepositoryPort {
    Mono<Solicitud> save(Solicitud s);
    Flux<Solicitud> findAll();
    Mono<Long> countByEstados(List<String> estados);
    Flux<Solicitud> findByEstadosPaged(List<String> estados, int page, int size);
}
