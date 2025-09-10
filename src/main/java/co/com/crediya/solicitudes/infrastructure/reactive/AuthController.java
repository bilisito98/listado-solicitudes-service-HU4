package co.com.crediya.solicitudes.infrastructure.reactive;

import co.com.crediya.solicitudes.application.usecase.LoginUseCase;
import co.com.crediya.solicitudes.domain.model.LoginRequest;
import co.com.crediya.solicitudes.domain.model.LoginResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/login")
    public Mono<ResponseEntity<LoginResponse>> login(@RequestBody LoginRequest loginRequest) {
        return loginUseCase.login(loginRequest)
                .map(ResponseEntity::ok)
                .onErrorResume(e -> Mono.just(ResponseEntity.status(401).build()));
    }
}
