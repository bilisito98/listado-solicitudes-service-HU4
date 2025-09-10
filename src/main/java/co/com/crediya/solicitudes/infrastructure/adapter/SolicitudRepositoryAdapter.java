package co.com.crediya.solicitudes.infrastructure.adapter;

import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import co.com.crediya.solicitudes.infrastructure.entity.SolicitudEntity;
import co.com.crediya.solicitudes.infrastructure.mapper.SolicitudMapper;
import co.com.crediya.solicitudes.infrastructure.repository.SolicitudR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SolicitudRepositoryAdapter implements SolicitudRepositoryPort {

    private final SolicitudR2dbcRepository repository;
    private final SolicitudMapper mapper;

    @Override
    public Mono<PagedResponseDto<SolicitudResponseDto>> findSolicitudesPorEstados(
            int page,
            int size,
            String estado,
            List<String> estadosValidos
    ) {
        int offset = page * size;

        Flux<SolicitudEntity> flux = (estado != null)
                ? repository.findByEstadoSolicitud(estado, size, offset)
                : repository.findByEstados(estadosValidos, size, offset);

        Mono<Long> total = (estado != null)
                ? repository.countByEstadoSolicitud(estado)
                : repository.countByEstados(estadosValidos);

        return flux
                .map(mapper::toDto)
                .collectList()
                .zipWith(total)
                .map(tuple -> new PagedResponseDto<>(
                        tuple.getT1(),
                        page,
                        size,
                        tuple.getT2()
                ));
    }
}
