package co.com.crediya.solicitudes.config;

import co.com.crediya.solicitudes.application.usecase.ListarSolicitudesUseCase;
import co.com.crediya.solicitudes.application.usecase.ListarSolicitudesUseCaseImpl;
import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.mapper.SolicitudMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public ListarSolicitudesUseCase listarSolicitudesUseCase(
            SolicitudRepositoryPort solicitudRepositoryPort,
            SolicitudMapper mapper
    ) {
        return new ListarSolicitudesUseCaseImpl(solicitudRepositoryPort, mapper);
    }
}
