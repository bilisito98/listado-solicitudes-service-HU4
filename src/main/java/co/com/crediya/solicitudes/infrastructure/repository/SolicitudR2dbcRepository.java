package co.com.crediya.solicitudes.infrastructure.repository;

import co.com.crediya.solicitudes.infrastructure.entity.SolicitudEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface SolicitudR2dbcRepository extends ReactiveCrudRepository<SolicitudEntity, Long> {

    @Query("SELECT * FROM solicitudes WHERE estado_solicitud = :estado LIMIT :size OFFSET :offset")
    Flux<SolicitudEntity> findByEstadoSolicitud(String estado, int size, int offset);

    @Query("SELECT * FROM solicitudes WHERE estado_solicitud IN (:estados) LIMIT :size OFFSET :offset")
    Flux<SolicitudEntity> findByEstados(List<String> estados, int size, int offset);

    @Query("SELECT COUNT(*) FROM solicitudes WHERE estado_solicitud = :estado")
    Mono<Long> countByEstadoSolicitud(String estado);

    @Query("SELECT COUNT(*) FROM solicitudes WHERE estado_solicitud IN (:estados)")
    Mono<Long> countByEstados(List<String> estados);
}
