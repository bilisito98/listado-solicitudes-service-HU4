package co.com.crediya.solicitudes.config;

import co.com.crediya.solicitudes.infrastructure.mapper.SolicitudMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SolicitudConfig {

    @Bean
    public SolicitudMapper solicitudMapper() {
        return new SolicitudMapper();
    }

}
