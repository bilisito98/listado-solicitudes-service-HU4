package co.com.crediya.solicitudes.domain.ports;

import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import reactor.core.publisher.Mono;

import java.util.List;

public interface SolicitudRepositoryPort {
    Mono<PagedResponseDto<SolicitudResponseDto>> findSolicitudesPorEstados(
            int page, int size, String estado, List<String> estadosValidos
    );
}
