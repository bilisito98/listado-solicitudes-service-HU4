package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.model.User;
import reactor.core.publisher.Mono;

public interface RegisterUserUseCase {
    Mono<User> register(User user, String callerRole);
}
