package co.com.crediya.solicitudes.domain.ports;

import co.com.crediya.solicitudes.domain.model.User;
import reactor.core.publisher.Mono;

public interface AuthRepositoryPort {
    Mono<User> findByCorreo(String correo);
}
