package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import co.com.crediya.solicitudes.infrastructure.mapper.SolicitudMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

class ListarSolicitudesUseCaseImplTest {

    private SolicitudRepositoryPort repository;
    private ListarSolicitudesUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(SolicitudRepositoryPort.class);

        // Mapper “fake” usando setters del DTO
        SolicitudMapper mapper = new SolicitudMapper() {
            public SolicitudResponseDto toDto(Solicitud s) {
                SolicitudResponseDto dto = new SolicitudResponseDto();
                dto.setNombre(s.getNombreCliente());
                dto.setEmail(s.getEmailCliente());
                dto.setMonto(s.getMonto());
                dto.setPlazo(s.getPlazo());
                dto.setTipoPrestamo(s.getTipoPrestamo());
                dto.setTasaInteres(s.getTasaInteres());
                dto.setEstadoSolicitud(s.getEstadoSolicitud());
                dto.setSalarioBase(s.getSalarioBase());
                dto.setMontoMensualSolicitud(s.getMontoMensualSolicitud());
                return dto;
            }
        };

        useCase = new ListarSolicitudesUseCaseImpl(repository, mapper);
    }

    private Solicitud buildSolicitud() {
        Solicitud solicitud = new Solicitud();
        solicitud.setMonto(BigDecimal.valueOf(10000));
        solicitud.setPlazo(12);
        solicitud.setEmailCliente("cliente@test.com");
        solicitud.setNombreCliente("Juan Pérez");
        solicitud.setTipoPrestamo("Personal");
        solicitud.setTasaInteres(5.5);
        solicitud.setEstadoSolicitud("Rechazadas");
        solicitud.setSalarioBase(BigDecimal.valueOf(2000));
        solicitud.setMontoMensualSolicitud(BigDecimal.valueOf(500));
        return solicitud;
    }

    @Test
    void shouldListarSolicitudesConEstadoEspecifico() {
        Solicitud solicitud = buildSolicitud();
        String estado = "Rechazadas";

        when(repository.countByEstados(List.of(estado))).thenReturn(Mono.just(1L));
        when(repository.findByEstadosPaged(eq(List.of(estado)), anyInt(), anyInt()))
                .thenReturn(Flux.just(solicitud));

        StepVerifier.create(useCase.listar(0, 10, estado))
                .expectNextMatches((PagedResponseDto<SolicitudResponseDto> result) -> {
                    List<SolicitudResponseDto> content = result.getContent();
                    return result.getTotalElements() == 1
                            && content.size() == 1
                            && content.get(0).getEstadoSolicitud().equals("Rechazadas")
                            && content.get(0).getEmail().equals("cliente@test.com")
                            && content.get(0).getNombre().equals("Juan Pérez")
                            && content.get(0).getMonto().compareTo(BigDecimal.valueOf(10000)) == 0;
                })
                .verifyComplete();
    }
}
