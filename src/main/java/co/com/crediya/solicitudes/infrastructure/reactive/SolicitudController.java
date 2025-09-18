package co.com.crediya.solicitudes.infrastructure.reactive;

import co.com.crediya.solicitudes.application.usecase.CreateSolicitudUseCase;
import co.com.crediya.solicitudes.application.usecase.ListarSolicitudesUseCase;
import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudRequestDto;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/solicitud")
public class SolicitudController {

    private final CreateSolicitudUseCase createSolicitudUseCase;
    private final ListarSolicitudesUseCase listarSolicitudesUseCase;

    public SolicitudController(CreateSolicitudUseCase createSolicitudUseCase,
                               ListarSolicitudesUseCase listarSolicitudesUseCase){
        this.createSolicitudUseCase = createSolicitudUseCase;
        this.listarSolicitudesUseCase = listarSolicitudesUseCase;
    }

    @PostMapping
    public Mono<ResponseEntity<SolicitudResponseDto>> crear(@RequestBody SolicitudRequestDto dto,
                                                            @RequestHeader(value = "X-Caller-Email", required = false) String callerEmail) {
        Solicitud s = new Solicitud();
        s.setDocumentoIdentidad(dto.getDocumentoIdentidad());
        s.setMonto(dto.getMonto());
        s.setPlazo(dto.getPlazo());
        s.setTipoPrestamo(dto.getTipoPrestamo());
        s.setNombreCliente(dto.getNombre());
        s.setEmailCliente(dto.getEmail());
        s.setSalarioBase(dto.getSalarioBase());
        return createSolicitudUseCase.create(s, callerEmail)
                .map(saved -> {
                    SolicitudResponseDto out = new SolicitudResponseDto();
                    out.setMonto(saved.getMonto());
                    out.setPlazo(saved.getPlazo());
                    out.setEmail(saved.getEmailCliente());
                    out.setNombre(saved.getNombreCliente());
                    out.setTipoPrestamo(saved.getTipoPrestamo());
                    out.setTasaInteres(saved.getTasaInteres());
                    out.setEstadoSolicitud(saved.getEstadoSolicitud());
                    out.setSalarioBase(saved.getSalarioBase());
                    out.setMontoMensualSolicitud(saved.getMontoMensualSolicitud());
                    return ResponseEntity.ok(out);
                })
                .onErrorResume(e -> Mono.just(ResponseEntity.badRequest().build()));
    }

    @GetMapping
    public Mono<ResponseEntity<PagedResponseDto<SolicitudResponseDto>>> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String estado) {
        return listarSolicitudesUseCase.listar(page, size, estado)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.badRequest().build()));
    }
}
