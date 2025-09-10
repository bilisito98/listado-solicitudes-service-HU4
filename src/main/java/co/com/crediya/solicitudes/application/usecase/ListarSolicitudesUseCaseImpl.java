package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarSolicitudesUseCaseImpl implements ListarSolicitudesUseCase {

    private final SolicitudRepositoryPort solicitudRepositoryPort;

    private static final List<String> ESTADOS_VALIDOS = Arrays.asList(
            "Pendiente de revisión",
            "Rechazadas",
            "Revisión manual"
    );

    @Override
    public Mono<PagedResponseDto<SolicitudResponseDto>> listarSolicitudes(int page, int size, String estado) {
        if (estado != null && !ESTADOS_VALIDOS.contains(estado)) {
            return Mono.error(new IllegalArgumentException("Estado no válido"));
        }
        return solicitudRepositoryPort.findSolicitudesPorEstados(page, size, estado, ESTADOS_VALIDOS);
    }
}
