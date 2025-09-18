package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import reactor.core.publisher.Mono;

public interface ListarSolicitudesUseCase {
    Mono<PagedResponseDto<SolicitudResponseDto>> listar(int page, int size, String estado);
}
