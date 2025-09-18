package co.com.crediya.solicitudes.domain.model;

import java.math.BigDecimal;

public class Solicitud {
    private Long id;
    private String documentoIdentidad;
    private BigDecimal monto;
    private Integer plazo;
    private String tipoPrestamo;
    private Double tasaInteres;
    private String estadoSolicitud;
    private String nombreCliente;
    private String emailCliente;
    private BigDecimal salarioBase;
    private BigDecimal montoMensualSolicitud;
    // getters/setters...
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
    public String getEstadoSolicitud(){return estadoSolicitud;}
    public void setEstadoSolicitud(String s){this.estadoSolicitud=s;}
    public String getNombreCliente(){return nombreCliente;}
    public void setNombreCliente(String n){this.nombreCliente=n;}
    public String getEmailCliente(){return emailCliente;}
    public void setEmailCliente(String e){this.emailCliente=e;}
    public Double getTasaInteres(){return tasaInteres;}
    public void setTasaInteres(Double ti){this.tasaInteres=ti;}
    public java.math.BigDecimal getSalarioBase(){return salarioBase;}
    public void setSalarioBase(java.math.BigDecimal sb){this.salarioBase=sb;}
    public java.math.BigDecimal getMontoMensualSolicitud(){return montoMensualSolicitud;}
    public void setMontoMensualSolicitud(java.math.BigDecimal m){this.montoMensualSolicitud=m;}
}
