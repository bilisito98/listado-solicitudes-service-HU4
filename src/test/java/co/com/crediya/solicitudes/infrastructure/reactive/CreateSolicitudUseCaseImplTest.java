package co.com.crediya.solicitudes.infrastructure.reactive;

import co.com.crediya.solicitudes.application.usecase.CreateSolicitudUseCaseImpl;
import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import co.com.crediya.solicitudes.domain.ports.UserRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class CreateSolicitudUseCaseImplTest {

    private SolicitudRepositoryPort solicitudRepository;
    private UserRepositoryPort userRepository;
    private CreateSolicitudUseCaseImpl useCase;

    @BeforeEach
    void setUp() {
        solicitudRepository = mock(SolicitudRepositoryPort.class);
        userRepository = mock(UserRepositoryPort.class);
        useCase = new CreateSolicitudUseCaseImpl(solicitudRepository, userRepository);
    }

    private Solicitud buildValidSolicitud() {
        Solicitud solicitud = new Solicitud();
        solicitud.setEmailCliente("test@correo.com");
        solicitud.setMonto(BigDecimal.valueOf(5000));
        solicitud.setPlazo(12);
        solicitud.setTipoPrestamo("PERSONAL");
        return solicitud;
    }

    private User buildUser() {
        User user = new User();
        user.setEmail("test@correo.com");
        return user;
    }

    @Test
    void createSolicitud_success() {
        Solicitud solicitud = buildValidSolicitud();
        User user = buildUser();

        when(userRepository.findByEmail(eq("test@correo.com"))).thenReturn(Mono.just(user));
        when(solicitudRepository.save(any(Solicitud.class))).thenAnswer(invocation -> {
            Solicitud saved = invocation.getArgument(0);
            saved.setId(1L);
            return Mono.just(saved);
        });

        StepVerifier.create(useCase.create(solicitud, "test@correo.com"))
                .expectNextMatches(s -> s.getId() != null && s.getEstadoSolicitud().equals("Pendiente de revisión"))
                .verifyComplete();

        verify(solicitudRepository, times(1)).save(any(Solicitud.class));
    }

    @Test
    void createSolicitud_userNotFound() {
        Solicitud solicitud = buildValidSolicitud();

        when(userRepository.findByEmail(eq("noexiste@correo.com"))).thenReturn(Mono.empty());

        StepVerifier.create(useCase.create(solicitud, "noexiste@correo.com"))
                .expectErrorMatches(e -> e instanceof RuntimeException && e.getMessage().equals("Usuario no existe"))
                .verify();

        verify(solicitudRepository, never()).save(any());
    }

    @Test
    void createSolicitud_notAuthorized() {
        Solicitud solicitud = buildValidSolicitud();
        User user = new User();
        user.setEmail("otro@correo.com");

        when(userRepository.findByEmail(eq("otro@correo.com"))).thenReturn(Mono.just(user));

        StepVerifier.create(useCase.create(solicitud, "otro@correo.com"))
                .expectErrorMatches(e -> e instanceof RuntimeException && e.getMessage().contains("No autorizado"))
                .verify();

        verify(solicitudRepository, never()).save(any());
    }

    @Test
    void createSolicitud_invalidMonto() {
        Solicitud solicitud = buildValidSolicitud();
        solicitud.setMonto(BigDecimal.ZERO);
        User user = buildUser();

        when(userRepository.findByEmail(eq("test@correo.com"))).thenReturn(Mono.just(user));

        StepVerifier.create(useCase.create(solicitud, "test@correo.com"))
                .expectError(IllegalArgumentException.class)
                .verify();

        verify(solicitudRepository, never()).save(any());
    }

    @Test
    void createSolicitud_invalidPlazo() {
        Solicitud solicitud = buildValidSolicitud();
        solicitud.setPlazo(0);
        User user = buildUser();

        when(userRepository.findByEmail(eq("test@correo.com"))).thenReturn(Mono.just(user));

        StepVerifier.create(useCase.create(solicitud, "test@correo.com"))
                .expectError(IllegalArgumentException.class)
                .verify();

        verify(solicitudRepository, never()).save(any());
    }

    @Test
    void createSolicitud_invalidTipoPrestamo() {
        Solicitud solicitud = buildValidSolicitud();
        solicitud.setTipoPrestamo("CREDITO_RARO");
        User user = buildUser();

        when(userRepository.findByEmail(eq("test@correo.com"))).thenReturn(Mono.just(user));

        StepVerifier.create(useCase.create(solicitud, "test@correo.com"))
                .expectError(IllegalArgumentException.class)
                .verify();

        verify(solicitudRepository, never()).save(any());
    }
}
