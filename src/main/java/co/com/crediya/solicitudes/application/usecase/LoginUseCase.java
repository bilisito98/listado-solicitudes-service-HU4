package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.model.LoginRequest;
import co.com.crediya.solicitudes.domain.model.LoginResponse;
import reactor.core.publisher.Mono;

public interface LoginUseCase {
    Mono<LoginResponse> login(LoginRequest request);
}
