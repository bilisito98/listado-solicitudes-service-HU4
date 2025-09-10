package co.com.crediya.solicitudes.infrastructure.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Objects;

@RestControllerAdvice
@Order(-2)
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(IllegalArgumentException.class)
    public Mono<ResponseEntity<ApiError>> handleBadRequest(IllegalArgumentException ex, ServerWebExchange exg) {
        log.warn("Manejo IllegalArgumentException: {}", ex.getMessage());
        ApiError err = buildApiError(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), exg);
        return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(MediaType.APPLICATION_JSON).body(err));
    }

    @ExceptionHandler(org.springframework.security.access.AccessDeniedException.class)
    public Mono<ResponseEntity<ApiError>> handleAccessDenied(Exception ex, ServerWebExchange exg) {
        log.warn("Acceso denegado: {}", ex.getMessage());
        ApiError err = buildApiError(HttpStatus.FORBIDDEN, "Forbidden", "No tiene permiso para acceder a este recurso", exg);
        return Mono.just(ResponseEntity.status(HttpStatus.FORBIDDEN).contentType(MediaType.APPLICATION_JSON).body(err));
    }

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<ApiError>> handleGeneric(Exception ex, ServerWebExchange exg) {
        log.error("Error no controlado", ex);
        ApiError err = buildApiError(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", "Ocurrió un error procesando la solicitud", exg);
        return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).contentType(MediaType.APPLICATION_JSON).body(err));
    }

    private ApiError buildApiError(HttpStatus status, String error, String message, ServerWebExchange exg) {
        ApiError api = new ApiError();
        api.setStatus(status.value());
        api.setError(error);
        api.setMessage(message);
        if (exg != null && exg.getRequest() != null) {
            api.setPath(Objects.toString(exg.getRequest().getPath(), ""));
        }
        return api;
    }
}
