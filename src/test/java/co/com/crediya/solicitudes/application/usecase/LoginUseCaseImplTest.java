package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.config.JwtProvider;
import co.com.crediya.solicitudes.domain.model.LoginRequest;
import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.UserRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.exception.UserNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.Set;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class LoginUseCaseImplTest {

    private UserRepositoryPort userRepository;
    private JwtProvider jwtProvider;
    private PasswordEncoder passwordEncoder;
    private LoginUseCaseImpl loginUseCase;

    @BeforeEach
    void setUp() {
        userRepository = Mockito.mock(UserRepositoryPort.class);
        jwtProvider = Mockito.mock(JwtProvider.class);
        passwordEncoder = Mockito.mock(PasswordEncoder.class);
        loginUseCase = new LoginUseCaseImpl(userRepository, jwtProvider, passwordEncoder);
    }

    private User buildUser() {
        User user = new User();
        user.setId(1L);
        user.setEmail("test@mail.com");
        user.setPasswordHash("encodedPass");
        user.setRoles(Set.of("ROLE_ADMIN", "ROLE_ASESOR"));
        return user;
    }

    @Test
    void shouldLoginSuccessfully() {
        User user = buildUser();
        LoginRequest request = new LoginRequest();
        request.setEmail("test@mail.com");
        request.setPassword("1234");

        when(userRepository.findByEmail("test@mail.com")).thenReturn(Mono.just(user));
        when(passwordEncoder.matches("1234", "encodedPass")).thenReturn(true);
        when(jwtProvider.generateToken(anyLong(), anyString(), anyString())).thenReturn("jwt-token");

        StepVerifier.create(loginUseCase.login(request))
                .expectNextMatches(resp -> resp.getToken().equals("jwt-token"))
                .verifyComplete();
    }

    @Test
    void shouldFailIfPasswordInvalid() {
        User user = buildUser();
        LoginRequest request = new LoginRequest();
        request.setEmail("test@mail.com");
        request.setPassword("wrongPass");

        when(userRepository.findByEmail("test@mail.com")).thenReturn(Mono.just(user));
        when(passwordEncoder.matches("wrongPass", "encodedPass")).thenReturn(false);

        StepVerifier.create(loginUseCase.login(request))
                .expectErrorMatches(err -> err.getMessage().contains("Credenciales inválidas"))
                .verify();
    }

    @Test
    void shouldFailIfUserNotFound() {
        LoginRequest request = new LoginRequest();
        request.setEmail("notfound@mail.com");
        request.setPassword("1234");

        when(userRepository.findByEmail("notfound@mail.com")).thenReturn(Mono.empty());

        StepVerifier.create(loginUseCase.login(request))
                .expectError(UserNotFoundException.class)
                .verify();
    }
}