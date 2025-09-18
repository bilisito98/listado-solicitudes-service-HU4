package co.com.crediya.solicitudes.infrastructure.reactive;

import co.com.crediya.solicitudes.application.usecase.RegisterUserUseCase;
import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.infrastructure.dto.UserRequestDto;
import co.com.crediya.solicitudes.infrastructure.dto.UserResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UserController {

    private final RegisterUserUseCase registerUserUseCase;

    public UserController(RegisterUserUseCase registerUserUseCase){
        this.registerUserUseCase = registerUserUseCase;
    }

    @PostMapping
    public Mono<ResponseEntity<UserResponseDto>> register(@RequestBody UserRequestDto dto,
                                                          @RequestHeader(value = "X-Caller-Role", required = false) String callerRole) {
        User u = new User();
        u.setNombres(dto.getNombres());
        u.setApellidos(dto.getApellidos());
        u.setFechaNacimiento(dto.getFechaNacimiento());
        u.setDireccion(dto.getDireccion());
        u.setTelefono(dto.getTelefono());
        u.setEmail(dto.getEmail());
        u.setSalarioBase(dto.getSalarioBase());
        u.setPasswordHash(dto.getPassword());

        return registerUserUseCase.register(u, callerRole)
                .map(saved -> {
                    UserResponseDto out = new UserResponseDto();
                    out.setId(saved.getId());
                    out.setNombres(saved.getNombres());
                    out.setApellidos(saved.getApellidos());
                    out.setEmail(saved.getEmail());
                    out.setSalarioBase(saved.getSalarioBase());
                    return ResponseEntity.ok(out);
                })
                .onErrorResume(e -> Mono.just(ResponseEntity.badRequest().build()));
    }
}
