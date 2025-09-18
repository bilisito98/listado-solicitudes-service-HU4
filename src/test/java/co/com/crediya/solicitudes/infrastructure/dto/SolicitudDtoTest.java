package co.com.crediya.solicitudes.infrastructure.dto;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class SolicitudDtoTest {

    @Test
    void testSolicitudRequestDto() {
        SolicitudRequestDto dto = new SolicitudRequestDto();
        dto.setDocumentoIdentidad("111");
        dto.setMonto(BigDecimal.valueOf(1000));
        dto.setPlazo(12);
        dto.setTipoPrestamo("PERSONAL");
        dto.setNombre("Juan");
        dto.setEmail("juan@test.com");

        assertEquals("111", dto.getDocumentoIdentidad());
        assertEquals("Juan", dto.getNombre());
        assertEquals("juan@test.com", dto.getEmail());
    }

    @Test
    void testSolicitudResponseDto() {
        SolicitudResponseDto dto = new SolicitudResponseDto();
        dto.setMonto(BigDecimal.valueOf(2000));
        dto.setPlazo(24);
        dto.setTipoPrestamo("VEHICULO");
        dto.setNombre("Maria");
        dto.setEmail("maria@test.com");
        dto.setEstadoSolicitud("APROBADO");

        assertEquals("Maria", dto.getNombre());
        assertEquals("VEHICULO", dto.getTipoPrestamo());
        assertEquals("APROBADO", dto.getEstadoSolicitud());
    }

    @Test
    void testPagedResponseDto() {
        PagedResponseDto<SolicitudResponseDto> paged = new PagedResponseDto<>();
        paged.setPage(0);
        paged.setSize(1);
        paged.setTotalElements(1L);
        paged.setContent(Collections.emptyList());

        assertEquals(0, paged.getPage());
        assertEquals(1, paged.getSize());
        assertEquals(1L, paged.getTotalElements());
        assertTrue(paged.getContent().isEmpty());
    }
}
