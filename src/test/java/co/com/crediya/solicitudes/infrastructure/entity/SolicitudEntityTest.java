package co.com.crediya.solicitudes.infrastructure.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SolicitudEntityTest {

    @Test
    void gettersAndSetters_work() {
        SolicitudEntity e = new SolicitudEntity();
        e.setId(1L);
        e.setNombre("Pedro");
        e.setEmail("pedro@test.com");
        e.setEstadoSolicitud("Procesado");
        e.setMonto(BigDecimal.valueOf(1234));
        assertEquals("Pedro", e.getNombre());
        assertEquals("pedro@test.com", e.getEmail());
        assertEquals("Procesado", e.getEstadoSolicitud());
        assertEquals(BigDecimal.valueOf(1234), e.getMonto());
    }
}
