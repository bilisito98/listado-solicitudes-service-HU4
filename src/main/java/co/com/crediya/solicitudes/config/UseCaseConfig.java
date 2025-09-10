package co.com.crediya.solicitudes.config;

import co.com.crediya.solicitudes.application.usecase.ListarSolicitudesUseCase;
import co.com.crediya.solicitudes.application.usecase.ListarSolicitudesUseCaseImpl;
import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {
    @Bean
    public ListarSolicitudesUseCase listarSolicitudesUseCase(SolicitudRepositoryPort repositoryPort) {
        return new ListarSolicitudesUseCaseImpl(repositoryPort);
    }
}
