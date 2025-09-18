package co.com.crediya.solicitudes.infrastructure.mapper;

import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.infrastructure.entity.SolicitudEntity;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SolicitudMapperTest {

    @Test
    void toDomain_and_toEntity_roundtrip() {
        SolicitudMapper mapper = new SolicitudMapper();

        // build entity
        SolicitudEntity e = new SolicitudEntity();
        e.setId(10L);
        e.setDocumentoIdentidad("12345");
        e.setMonto(BigDecimal.valueOf(10000));
        e.setPlazo(24);
        e.setTipoPrestamo("PERSONAL");
        e.setTasaInteres(1.5);
        e.setEstadoSolicitud("Pendiente");
        e.setNombre("Juan Perez");
        e.setEmail("juan@test.com");
        e.setSalarioBase(BigDecimal.valueOf(2000000));
        e.setMontoMensualSolicitud(BigDecimal.valueOf(50000));

        Solicitud domain = mapper.toDomain(e);
        assertNotNull(domain);
        assertEquals(e.getId(), domain.getId());
        assertEquals(e.getNombre(), domain.getNombreCliente());
        assertEquals(e.getEmail(), domain.getEmailCliente());
        assertEquals(e.getEstadoSolicitud(), domain.getEstadoSolicitud());
        assertEquals(e.getMonto(), domain.getMonto());

        // domain -> entity
        Solicitud s = new Solicitud();
        s.setId(20L);
        s.setDocumentoIdentidad("98765");
        s.setMonto(BigDecimal.valueOf(5000));
        s.setPlazo(12);
        s.setTipoPrestamo("HIPOTECARIO");
        s.setTasaInteres(2.1);
        s.setEstadoSolicitud("Aprobada");
        s.setNombreCliente("Maria Lopez");
        s.setEmailCliente("maria@test.com");
        s.setSalarioBase(BigDecimal.valueOf(1500000));
        s.setMontoMensualSolicitud(BigDecimal.valueOf(40000));

        SolicitudEntity ent = mapper.toEntity(s);
        assertNotNull(ent);
        assertEquals(s.getNombreCliente(), ent.getNombre());
        assertEquals(s.getEmailCliente(), ent.getEmail());
        assertEquals(s.getEstadoSolicitud(), ent.getEstadoSolicitud());
        assertEquals(s.getMonto(), ent.getMonto());
    }
}
