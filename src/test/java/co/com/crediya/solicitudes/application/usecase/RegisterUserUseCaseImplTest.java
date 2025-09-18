package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.UserRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.HashSet;
import java.util.Set;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class RegisterUserUseCaseImplTest {

    private UserRepositoryPort userRepository;
    private PasswordEncoder passwordEncoder;
    private RegisterUserUseCaseImpl registerUserUseCase;

    @BeforeEach
    void setUp() {
        userRepository = Mockito.mock(UserRepositoryPort.class);
        passwordEncoder = Mockito.mock(PasswordEncoder.class);
        registerUserUseCase = new RegisterUserUseCaseImpl(userRepository, passwordEncoder);
    }

    private User buildUser(String email, String password) {
        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(password);
        user.setRoles(new HashSet<>(Set.of("ROLE_USER")));
        user.setNombres("Test");
        user.setApellidos("User");
        user.setFechaNacimiento("1990-01-01");
        user.setDireccion("Calle Falsa 123");
        user.setTelefono("1234567890");
        user.setSalarioBase(1000.0);
        return user;
    }

    @Test
    void shouldRegisterUserSuccessfully() {
        User user = buildUser("test@mail.com", "1234");

        when(userRepository.findByEmail(user.getEmail())).thenReturn(Mono.empty());
        when(passwordEncoder.encode("1234")).thenReturn("encodedPass");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User u = invocation.getArgument(0);
            return Mono.just(u);
        });

        StepVerifier.create(registerUserUseCase.register(user, "ROLE_ADMIN"))
                .expectNextMatches(savedUser ->
                        "test@mail.com".equals(savedUser.getEmail()) &&
                                "encodedPass".equals(savedUser.getPasswordHash()) &&
                                savedUser.getRoles().contains("ROLE_USER")
                )
                .verifyComplete();
    }

    @Test
    void shouldFailWhenUserAlreadyExists() {
        User existingUser = buildUser("test@mail.com", "1234");

        when(userRepository.findByEmail(existingUser.getEmail())).thenReturn(Mono.just(existingUser));

        StepVerifier.create(registerUserUseCase.register(existingUser, "ROLE_ADMIN"))
                .expectErrorMatches(err -> err.getMessage().contains("email ya registrado"))
                .verify();
    }

    @Test
    void shouldFailWhenSaveReturnsError() {
        User newUser = buildUser("new@mail.com", "1234");

        when(userRepository.findByEmail(newUser.getEmail())).thenReturn(Mono.empty());
        when(passwordEncoder.encode("1234")).thenReturn("encodedPass");
        when(userRepository.save(any(User.class)))
                .thenReturn(Mono.error(new RuntimeException("Error al guardar")));

        StepVerifier.create(registerUserUseCase.register(newUser, "ROLE_ADMIN"))
                .expectErrorMatches(err -> err.getMessage().contains("Error al guardar"))
                .verify();
    }

    @Test
    void shouldFailWhenCallerRoleIsNotAdminOrAsesor() {
        User user = buildUser("test@mail.com", "1234");

        StepVerifier.create(registerUserUseCase.register(user, "ROLE_USER"))
                .expectErrorMatches(err -> err.getMessage().contains("No autorizado"))
                .verify();
    }

    @Test
    void shouldFailWhenRequiredFieldsMissing() {
        User user = new User();

        StepVerifier.create(registerUserUseCase.register(user, "ROLE_ADMIN"))
                .expectErrorMatches(err -> err.getMessage().contains("nombres es requerido"))
                .verify();
    }
}
