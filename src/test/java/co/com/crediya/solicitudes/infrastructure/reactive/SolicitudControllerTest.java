package co.com.crediya.solicitudes.infrastructure.reactive;

import co.com.crediya.solicitudes.application.usecase.CreateSolicitudUseCase;
import co.com.crediya.solicitudes.application.usecase.ListarSolicitudesUseCase;
import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudRequestDto;
import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import co.com.crediya.solicitudes.infrastructure.dto.PagedResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;

class SolicitudControllerTest {

    private CreateSolicitudUseCase createSolicitudUseCase;
    private ListarSolicitudesUseCase listarSolicitudesUseCase;
    private SolicitudController controller;

    @BeforeEach
    void setUp() {
        createSolicitudUseCase = Mockito.mock(CreateSolicitudUseCase.class);
        listarSolicitudesUseCase = Mockito.mock(ListarSolicitudesUseCase.class);
        controller = new SolicitudController(createSolicitudUseCase, listarSolicitudesUseCase);
    }

    @Test
    void testCrearSolicitudOk() {
        Solicitud solicitud = new Solicitud();
        solicitud.setMonto(BigDecimal.valueOf(1000));
        solicitud.setPlazo(12);
        solicitud.setTipoPrestamo("PERSONAL");
        solicitud.setNombreCliente("Juan Perez");
        solicitud.setEmailCliente("juan@test.com");
        solicitud.setEstadoSolicitud("Pendiente");

        Mockito.when(createSolicitudUseCase.create(any(Solicitud.class), any(String.class)))
                .thenReturn(Mono.just(solicitud));

        SolicitudRequestDto dto = new SolicitudRequestDto();
        dto.setMonto(BigDecimal.valueOf(1000));
        dto.setPlazo(12);
        dto.setTipoPrestamo("PERSONAL");
        dto.setNombre("Juan Perez");
        dto.setEmail("juan@test.com");

        StepVerifier.create(controller.crear(dto, "juan@test.com"))
                .assertNext((ResponseEntity<SolicitudResponseDto> response) -> {
                    assertEquals(200, response.getStatusCode().value());
                    SolicitudResponseDto body = response.getBody();
                    assertEquals("Juan Perez", body.getNombre());
                    assertEquals("juan@test.com", body.getEmail());
                    assertEquals("PERSONAL", body.getTipoPrestamo());
                })
                .verifyComplete();
    }

    @Test
    void testCrearSolicitudError() {
        Mockito.when(createSolicitudUseCase.create(any(Solicitud.class), any(String.class)))
                .thenReturn(Mono.error(new RuntimeException("Error")));

        SolicitudRequestDto dto = new SolicitudRequestDto();
        dto.setEmail("juan@test.com");

        StepVerifier.create(controller.crear(dto, "juan@test.com"))
                .assertNext((ResponseEntity<SolicitudResponseDto> response) ->
                        assertEquals(400, response.getStatusCode().value()))
                .verifyComplete();
    }

    @Test
    void testListarSolicitudesOk() {
        SolicitudResponseDto dto = new SolicitudResponseDto();
        dto.setNombre("Cliente Test");
        dto.setEmail("cliente@test.com");
        dto.setTipoPrestamo("PERSONAL");
        dto.setMonto(BigDecimal.valueOf(2000));

        PagedResponseDto<SolicitudResponseDto> paged = new PagedResponseDto<>();
        paged.setPage(0);
        paged.setSize(1);
        paged.setTotalElements(1L);
        paged.setContent(Collections.singletonList(dto));

        Mockito.when(listarSolicitudesUseCase.listar(0, 10, null))
                .thenReturn(Mono.just(paged));

        StepVerifier.create(controller.listar(0, 10, null))
                .assertNext((ResponseEntity<PagedResponseDto<SolicitudResponseDto>> response) -> {
                    assertEquals(200, response.getStatusCode().value());
                    assertEquals(1L, response.getBody().getTotalElements());
                    assertEquals(1, response.getBody().getContent().size());
                    assertEquals("Cliente Test", response.getBody().getContent().get(0).getNombre());
                })
                .verifyComplete();
    }

    @Test
    void testListarSolicitudesError() {
        Mockito.when(listarSolicitudesUseCase.listar(0, 10, null))
                .thenReturn(Mono.error(new RuntimeException("Error")));

        StepVerifier.create(controller.listar(0, 10, null))
                .assertNext((ResponseEntity<PagedResponseDto<SolicitudResponseDto>> response) ->
                        assertEquals(400, response.getStatusCode().value()))
                .verifyComplete();
    }
}
