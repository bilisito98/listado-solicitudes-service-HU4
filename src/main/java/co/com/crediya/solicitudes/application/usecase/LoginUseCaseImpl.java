package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.config.JwtProvider;
import co.com.crediya.solicitudes.infrastructure.exception.UserNotFoundException;
import co.com.crediya.solicitudes.domain.model.LoginRequest;
import co.com.crediya.solicitudes.domain.model.LoginResponse;
import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.UserRepositoryPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.stream.Collectors;

@Service
public class LoginUseCaseImpl implements LoginUseCase {

    private final UserRepositoryPort userRepository;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;

    public LoginUseCaseImpl(UserRepositoryPort userRepository,
                            JwtProvider jwtProvider,
                            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtProvider = jwtProvider;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Mono<LoginResponse> login(LoginRequest request) {
        return userRepository.findByEmail(request.getEmail())
                .switchIfEmpty(Mono.error(new UserNotFoundException("Usuario no encontrado")))
                .flatMap(user -> validatePassword(user, request.getPassword()));
    }

    private Mono<LoginResponse> validatePassword(User user, String rawPassword) {
        if (passwordEncoder.matches(rawPassword, user.getPasswordHash())) {
            String token = jwtProvider.generateToken(
                    user.getId(),
                    user.getEmail(),
                    user.getRoles().stream().collect(Collectors.joining(","))
            );
            return Mono.just(new LoginResponse(token));
        } else {
            return Mono.error(new RuntimeException("Credenciales inválidas"));
        }
    }
}
