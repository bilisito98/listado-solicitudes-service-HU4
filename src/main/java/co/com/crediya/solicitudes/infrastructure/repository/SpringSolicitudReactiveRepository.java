package co.com.crediya.solicitudes.infrastructure.repository;

import co.com.crediya.solicitudes.infrastructure.entity.SolicitudEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.util.List;

public interface SpringSolicitudReactiveRepository extends ReactiveCrudRepository<SolicitudEntity, Long> {
    Flux<SolicitudEntity> findByEstadoSolicitudIn(List<String> estados);
}
