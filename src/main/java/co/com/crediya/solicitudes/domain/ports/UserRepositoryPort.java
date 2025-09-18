package co.com.crediya.solicitudes.domain.ports;

import co.com.crediya.solicitudes.domain.model.User;
import reactor.core.publisher.Mono;

public interface UserRepositoryPort {
    Mono<User> findByEmail(String email);
    Mono<User> findById(Long id);
    Mono<User> save(User user);
    Mono<Boolean> existsByEmail(String email);
}
