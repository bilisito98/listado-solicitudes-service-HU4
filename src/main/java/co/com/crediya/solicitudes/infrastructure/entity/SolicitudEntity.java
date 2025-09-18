package co.com.crediya.solicitudes.infrastructure.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Table("solicitudes")
public class SolicitudEntity {
    @Id
    private Long id;
    private String documentoIdentidad;
    private BigDecimal monto;
    private Integer plazo;
    private String tipoPrestamo;
    private Double tasaInteres;
    private String estadoSolicitud;
    private String nombre;
    private String email;
    private BigDecimal salarioBase;
    private BigDecimal montoMensualSolicitud;
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getDocumentoIdentidad(){return documentoIdentidad;}
    public void setDocumentoIdentidad(String d){this.documentoIdentidad=d;}
    public BigDecimal getMonto(){return monto;}
    public void setMonto(BigDecimal m){this.monto=m;}
    public Integer getPlazo(){return plazo;}
    public void setPlazo(Integer p){this.plazo=p;}
    public String getTipoPrestamo(){return tipoPrestamo;}
    public void setTipoPrestamo(String t){this.tipoPrestamo=t;}
    public Double getTasaInteres(){return tasaInteres;}
    public void setTasaInteres(Double t){this.tasaInteres=t;}
    public String getEstadoSolicitud(){return estadoSolicitud;}
    public void setEstadoSolicitud(String e){this.estadoSolicitud=e;}
    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public BigDecimal getSalarioBase(){return salarioBase;}
    public void setSalarioBase(BigDecimal s){this.salarioBase=s;}
    public BigDecimal getMontoMensualSolicitud(){return montoMensualSolicitud;}
    public void setMontoMensualSolicitud(BigDecimal m){this.montoMensualSolicitud=m;}
}
