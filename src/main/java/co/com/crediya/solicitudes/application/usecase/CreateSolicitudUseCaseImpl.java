package co.com.crediya.solicitudes.application.usecase;

import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.domain.model.User;
import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import co.com.crediya.solicitudes.domain.ports.UserRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateSolicitudUseCaseImpl implements CreateSolicitudUseCase {

    private final Logger log = LoggerFactory.getLogger(CreateSolicitudUseCaseImpl.class);
    private final SolicitudRepositoryPort solicitudRepository;
    private final UserRepositoryPort userRepository;

    public CreateSolicitudUseCaseImpl(SolicitudRepositoryPort solicitudRepository, UserRepositoryPort userRepository) {
        this.solicitudRepository = solicitudRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Mono<Solicitud> create(Solicitud solicitud, String callerEmail) {
        log.trace("CreateSolicitudUseCase.create called by {}", callerEmail);
        // validate client matches caller (only client can create for themself)
        return userRepository.findByEmail(callerEmail)
                .switchIfEmpty(Mono.error(new RuntimeException("Usuario no existe")))
                .flatMap(user -> {
                    // in a real app we'd check that user is cliente role, but assume if not admin/asesor
                    if(user.getEmail()==null || !user.getEmail().equalsIgnoreCase(solicitud.getEmailCliente())){
                        return Mono.error(new RuntimeException("No autorizado para crear solicitud para otro usuario"));
                    }
                    // basic validations
                    if(solicitud.getMonto()==null || solicitud.getMonto().doubleValue() <= 0) return Mono.error(new IllegalArgumentException("Monto inválido"));
                    if(solicitud.getPlazo()==null || solicitud.getPlazo() <= 0) return Mono.error(new IllegalArgumentException("Plazo inválido"));
                    // tipoPrestamo check - simple example
                    if(solicitud.getTipoPrestamo()==null || (!(solicitud.getTipoPrestamo().equalsIgnoreCase("PERSONAL") || solicitud.getTipoPrestamo().equalsIgnoreCase("HIPOTECARIO")))){
                        return Mono.error(new IllegalArgumentException("Tipo de préstamo inválido"));
                    }
                    solicitud.setEstadoSolicitud("Pendiente de revisión");
                    return solicitudRepository.save(solicitud);
                });
    }
}
