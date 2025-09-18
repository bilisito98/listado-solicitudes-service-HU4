package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.UserRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegisterUserUseCaseImpl implements RegisterUserUseCase {

    private final Logger log = LoggerFactory.getLogger(RegisterUserUseCaseImpl.class);
    private final UserRepositoryPort userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterUserUseCaseImpl(UserRepositoryPort userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public Mono<User> register(User user, String callerRole) {
        log.trace("RegisterUserUseCase.register called by role {}", callerRole);
        // only ADMIN or ASESOR can register users
        if(callerRole==null || !(callerRole.contains("ROLE_ADMIN") || callerRole.contains("ROLE_ASESOR"))){
            return Mono.error(new RuntimeException("No autorizado para registrar usuarios"));
        }
        // basic validations
        if(user.getNombres()==null || user.getNombres().trim().isEmpty()) return Mono.error(new IllegalArgumentException("nombres es requerido"));
        if(user.getApellidos()==null || user.getApellidos().trim().isEmpty()) return Mono.error(new IllegalArgumentException("apellidos es requerido"));
        if(user.getEmail()==null || user.getEmail().trim().isEmpty()) return Mono.error(new IllegalArgumentException("email es requerido"));
        if(user.getSalarioBase()==null) return Mono.error(new IllegalArgumentException("salario_base es requerido"));
        if(user.getSalarioBase() < 0 || user.getSalarioBase() > 15000000) return Mono.error(new IllegalArgumentException("salario_base fuera de rango"));

        return userRepository.findByEmail(user.getEmail())
                .flatMap(existing -> Mono.<User>error(new IllegalArgumentException("email ya registrado")))
                .switchIfEmpty(Mono.defer(() -> {
                    user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
                    return userRepository.save(user);
                }));
    }
}
