package co.com.crediya.solicitudes.infrastructure.dto;

import java.math.BigDecimal;
public class SolicitudResponseDto {
    private BigDecimal monto;
    private Integer plazo;
    private String email;
    private String nombre;
    private String tipoPrestamo;
    private Double tasaInteres;
    private String estadoSolicitud;
    private BigDecimal salarioBase;
    private BigDecimal montoMensualSolicitud;
    public BigDecimal getMonto(){return monto;}
    public void setMonto(BigDecimal m){this.monto=m;}
    public Integer getPlazo(){return plazo;}
    public void setPlazo(Integer p){this.plazo=p;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}
    public String getTipoPrestamo(){return tipoPrestamo;}
    public void setTipoPrestamo(String t){this.tipoPrestamo=t;}
    public Double getTasaInteres(){return tasaInteres;}
    public void setTasaInteres(Double d){this.tasaInteres=d;}
    public String getEstadoSolicitud(){return estadoSolicitud;}
    public void setEstadoSolicitud(String e){this.estadoSolicitud=e;}
    public BigDecimal getSalarioBase(){return salarioBase;}
    public void setSalarioBase(BigDecimal s){this.salarioBase=s;}
    public BigDecimal getMontoMensualSolicitud(){return montoMensualSolicitud;}
    public void setMontoMensualSolicitud(BigDecimal m){this.montoMensualSolicitud=m;}
}
