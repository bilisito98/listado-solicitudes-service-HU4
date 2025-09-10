package co.com.crediya.solicitudes.infrastructure.mapper;

import co.com.crediya.solicitudes.infrastructure.dto.SolicitudResponseDto;
import co.com.crediya.solicitudes.infrastructure.entity.SolicitudEntity;
import org.springframework.stereotype.Component;

@Component
public class SolicitudMapper {

    public SolicitudResponseDto toDto(SolicitudEntity entity) {
        return new SolicitudResponseDto(
                entity.getMonto() != null ? entity.getMonto().doubleValue() : null,
                entity.getPlazo(),
                entity.getEmail(),
                entity.getNombre(),
                entity.getTipoPrestamo(),
                entity.getTasaInteres() != null ? entity.getTasaInteres().doubleValue() : null,
                entity.getEstadoSolicitud(),
                entity.getSalarioBase() != null ? entity.getSalarioBase().doubleValue() : null,
                entity.getMontoMensualSolicitud() != null ? entity.getMontoMensualSolicitud().doubleValue() : null
        );
    }
}
