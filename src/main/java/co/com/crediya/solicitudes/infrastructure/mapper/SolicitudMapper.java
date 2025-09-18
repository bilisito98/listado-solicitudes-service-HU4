package co.com.crediya.solicitudes.infrastructure.mapper;

import co.com.crediya.solicitudes.domain.model.Solicitud;
import co.com.crediya.solicitudes.infrastructure.entity.SolicitudEntity;
import org.springframework.stereotype.Component;

@Component
public class SolicitudMapper {

    public Solicitud toDomain(SolicitudEntity e){
        if(e==null) return null;
        Solicitud s = new Solicitud();
        s.setId(e.getId());
        s.setDocumentoIdentidad(e.getDocumentoIdentidad());
        s.setMonto(e.getMonto());
        s.setPlazo(e.getPlazo());
        s.setTipoPrestamo(e.getTipoPrestamo());
        s.setTasaInteres(e.getTasaInteres());
        s.setEstadoSolicitud(e.getEstadoSolicitud());
        s.setNombreCliente(e.getNombre());
        s.setEmailCliente(e.getEmail());
        s.setSalarioBase(e.getSalarioBase());
        s.setMontoMensualSolicitud(e.getMontoMensualSolicitud());
        return s;
    }

    public SolicitudEntity toEntity(Solicitud s){
        if(s==null) return null;
        SolicitudEntity e = new SolicitudEntity();
        e.setId(s.getId());
        e.setDocumentoIdentidad(s.getDocumentoIdentidad());
        e.setMonto(s.getMonto());
        e.setPlazo(s.getPlazo());
        e.setTipoPrestamo(s.getTipoPrestamo());
        e.setTasaInteres(s.getTasaInteres());
        e.setEstadoSolicitud(s.getEstadoSolicitud());
        e.setNombre(s.getNombreCliente());
        e.setEmail(s.getEmailCliente());
        e.setSalarioBase(s.getSalarioBase());
        e.setMontoMensualSolicitud(s.getMontoMensualSolicitud());
        return e;
    }
}
