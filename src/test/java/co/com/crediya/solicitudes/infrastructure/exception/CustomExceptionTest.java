package co.com.crediya.solicitudes.infrastructure.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomExceptionTest {

    @Test
    void constructors_and_message() {
        CustomException ex = new CustomException("Error de prueba");
        assertEquals("Error de prueba", ex.getMessage());

        Throwable cause = new RuntimeException("causa");
        CustomException ex2 = new CustomException("Error con causa", cause);
        assertEquals("Error con causa", ex2.getMessage());
        assertEquals(cause, ex2.getCause());
    }
}
