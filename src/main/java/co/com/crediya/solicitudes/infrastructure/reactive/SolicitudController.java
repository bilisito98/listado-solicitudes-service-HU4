package co.com.crediya.solicitudes.infrastructure.reactive;

import co.com.crediya.solicitudes.application.usecase.ListarSolicitudesUseCase;
import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/solicitud")
@RequiredArgsConstructor
@Tag(name = "Solicitudes", description = "Operaciones relacionadas con solicitudes")
public class SolicitudController {

    private final ListarSolicitudesUseCase listarSolicitudesUseCase;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('ASESOR')")
    @Operation(
            summary = "Listar solicitudes",
            description = "Obtiene una lista paginada de solicitudes en estado Pendiente de revisión, Rechazadas o Revisión manual"
    )
    public Mono<PagedResponseDto<SolicitudResponseDto>> listar(
            @Parameter(description = "Número de página", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Tamaño de página", example = "10")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Estado opcional para filtrar (ej: Pendiente de revisión)")
            @RequestParam(required = false) String estado
    ) {
        return listarSolicitudesUseCase.listarSolicitudes(page, size, estado);
    }
}
