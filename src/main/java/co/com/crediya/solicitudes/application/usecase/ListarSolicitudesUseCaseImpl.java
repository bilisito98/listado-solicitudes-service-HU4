package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import co.com.crediya.solicitudes.infrastructure.mapper.SolicitudMapper;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListarSolicitudesUseCaseImpl implements ListarSolicitudesUseCase {

    private final SolicitudRepositoryPort solicitudPort;
    private final SolicitudMapper mapper;

    private static final List<String> ESTADOS_VALIDOS = Arrays.asList(
            "Pendiente de revisión",
            "Rechazadas",
            "Revisión manual"
    );

    public ListarSolicitudesUseCaseImpl(SolicitudRepositoryPort solicitudPort, SolicitudMapper mapper){
        this.solicitudPort = solicitudPort;
        this.mapper = mapper;
    }

    @Override
    public Mono<PagedResponseDto<SolicitudResponseDto>> listar(int page, int size, String estado) {
        List<String> estados = (estado != null) ? Arrays.asList(estado) : ESTADOS_VALIDOS;
        return solicitudPort.countByEstados(estados)
                .flatMap(total -> solicitudPort.findByEstadosPaged(estados,page,size)
                        .map(s -> {
                            SolicitudResponseDto dto = new SolicitudResponseDto();
                            dto.setMonto(s.getMonto());
                            dto.setPlazo(s.getPlazo());
                            dto.setEmail(s.getEmailCliente());
                            dto.setNombre(s.getNombreCliente());
                            dto.setTipoPrestamo(s.getTipoPrestamo());
                            dto.setTasaInteres(s.getTasaInteres());
                            dto.setEstadoSolicitud(s.getEstadoSolicitud());
                            dto.setSalarioBase(s.getSalarioBase());
                            dto.setMontoMensualSolicitud(s.getMontoMensualSolicitud());
                            return dto;
                        })
                        .collectList()
                        .map(list -> new PagedResponseDto<>(list, page, size, total))
                );
    }
}
