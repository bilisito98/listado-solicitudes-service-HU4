package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.model.Solicitud;
import reactor.core.publisher.Mono;

public interface CreateSolicitudUseCase {
    Mono<Solicitud> create(Solicitud solicitud, String callerEmail);
}
