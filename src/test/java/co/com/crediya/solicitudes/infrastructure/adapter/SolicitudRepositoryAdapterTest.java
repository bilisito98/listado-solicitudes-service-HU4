package co.com.crediya.solicitudes.infrastructure.adapter;

import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.infrastructure.entity.SolicitudEntity;
import co.com.crediya.solicitudes.infrastructure.mapper.SolicitudMapper;
import co.com.crediya.solicitudes.infrastructure.repository.SpringSolicitudReactiveRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class SolicitudRepositoryAdapterTest {

    private SpringSolicitudReactiveRepository repository;
    private SolicitudMapper mapper;
    private SolicitudRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        repository = Mockito.mock(SpringSolicitudReactiveRepository.class);
        mapper = new SolicitudMapper();
        adapter = new SolicitudRepositoryAdapter(repository, mapper);
    }

    @Test
    void testSaveSolicitud() {
        Solicitud solicitud = new Solicitud();
        solicitud.setId(1L);
        solicitud.setNombreCliente("Juan");
        solicitud.setEstadoSolicitud("Activo");
        solicitud.setMonto(BigDecimal.valueOf(5000));

        SolicitudEntity entity = mapper.toEntity(solicitud);

        when(repository.save(any(SolicitudEntity.class))).thenReturn(Mono.just(entity));

        Mono<Solicitud> result = adapter.save(solicitud);

        assertEquals("Juan", result.block().getNombreCliente());
        verify(repository, times(1)).save(any(SolicitudEntity.class));
    }

    @Test
    void testFindAllSolicitudes() {
        SolicitudEntity e1 = new SolicitudEntity();
        e1.setId(1L);
        e1.setNombre("Maria");
        e1.setEstadoSolicitud("Pendiente");
        e1.setMonto(BigDecimal.valueOf(3000));

        when(repository.findAll()).thenReturn(Flux.just(e1));

        Flux<Solicitud> result = adapter.findAll();

        assertEquals(1, result.collectList().block().size());
        verify(repository, times(1)).findAll();
    }
}
