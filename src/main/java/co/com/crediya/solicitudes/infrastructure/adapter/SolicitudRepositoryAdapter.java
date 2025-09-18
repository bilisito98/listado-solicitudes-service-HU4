package co.com.crediya.solicitudes.infrastructure.adapter;

import co.com.crediya.solicitudes.domain.model.gateway.SolicitudGateway;
import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.domain.ports.SolicitudRepositoryPort;
import co.com.crediya.solicitudes.infrastructure.mapper.SolicitudMapper;
import co.com.crediya.solicitudes.infrastructure.repository.SpringSolicitudReactiveRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class SolicitudRepositoryAdapter implements SolicitudRepositoryPort, SolicitudGateway {

    private final SpringSolicitudReactiveRepository repository;
    private final SolicitudMapper mapper;

    public SolicitudRepositoryAdapter(SpringSolicitudReactiveRepository repository, SolicitudMapper mapper){
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Solicitud> save(Solicitud s) {
        // default state if null
        if(s.getEstadoSolicitud()==null) s.setEstadoSolicitud("Pendiente de revisión");
        return repository.save(mapper.toEntity(s)).map(mapper::toDomain);
    }

    @Override
    public Flux<Solicitud> findAll() {
        return repository.findAll().map(mapper::toDomain);
    }

    @Override
    public Mono<Long> countByEstados(List<String> estados) {
        return repository.findByEstadoSolicitudIn(estados).count();
    }

    @Override
    public Flux<Solicitud> findByEstadosPaged(List<String> estados, int page, int size) {
        return repository.findByEstadoSolicitudIn(estados)
                .map(mapper::toDomain)
                .skip((long) page * size)
                .take(size);
    }
}
