package co.com.crediya.solicitudes.infrastructure.reactive;

import co.com.crediya.solicitudes.application.usecase.LoginUseCase;
import co.com.crediya.solicitudes.domain.model.LoginRequest;
import co.com.crediya.solicitudes.infrastructure.dto.LoginRequestDto;
import co.com.crediya.solicitudes.infrastructure.dto.LoginResponseDto;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<LoginResponseDto>> login(@RequestBody LoginRequestDto req) {
        LoginRequest r = new LoginRequest();
        r.setEmail(req.getEmail());
        r.setPassword(req.getPassword());
        return loginUseCase.login(r)
                .map(lr -> ResponseEntity.ok(new LoginResponseDto(lr.getToken())))
                .onErrorResume(e -> Mono.just(ResponseEntity.status(401).build()));
    }
}
