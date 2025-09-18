package co.com.crediya.solicitudes.infrastructure.exception;

import org.junit.jupiter.api.Test;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ServerWebExchange;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    @Test
    void handlers_return_expected_status_and_body() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();

        // IllegalArgumentException -> 400
        ResponseEntity<ApiError> r1 = handler.handleBadRequest(new IllegalArgumentException("Dato inválido"), null).block();
        assertNotNull(r1);
        assertEquals(400, r1.getStatusCodeValue());
        assertNotNull(r1.getBody());
        assertEquals("Dato inválido", r1.getBody().getMessage());

        // AccessDenied -> 403
        ResponseEntity<ApiError> r2 = handler.handleAccessDenied(new AccessDeniedException("Acceso denegado"), null).block();
        assertNotNull(r2);
        assertEquals(403, r2.getStatusCodeValue());

        // Generic -> 500
        ResponseEntity<ApiError> r3 = handler.handleGeneric(new RuntimeException("Falla general"), null).block();
        assertNotNull(r3);
        assertEquals(500, r3.getStatusCodeValue());
    }
}
