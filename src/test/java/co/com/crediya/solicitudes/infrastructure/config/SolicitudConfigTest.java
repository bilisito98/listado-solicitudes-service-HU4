package co.com.crediya.solicitudes.infrastructure.config;

import co.com.crediya.solicitudes.infrastructure.mapper.SolicitudMapper;
import co.com.crediya.solicitudes.config.SolicitudConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolicitudConfigTest {

    @Test
    void bean_solicitudMapper_present() {
        SolicitudConfig cfg = new SolicitudConfig();
        SolicitudMapper mapper = cfg.solicitudMapper();
        assertNotNull(mapper);
    }
}