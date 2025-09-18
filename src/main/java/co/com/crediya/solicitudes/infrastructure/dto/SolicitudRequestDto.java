package co.com.crediya.solicitudes.infrastructure.dto;

import java.math.BigDecimal;
public class SolicitudRequestDto {
    private String documentoIdentidad;
    private BigDecimal monto;
    private Integer plazo;
    private String tipoPrestamo;
    private String nombre;
    private String email;
    private BigDecimal salarioBase;
    public String getDocumentoIdentidad(){return documentoIdentidad;}
    public void setDocumentoIdentidad(String d){this.documentoIdentidad=d;}
    public java.math.BigDecimal getMonto(){return monto;}
    public void setMonto(java.math.BigDecimal m){this.monto=m;}
    public Integer getPlazo(){return plazo;}
    public void setPlazo(Integer p){this.plazo=p;}
    public String getTipoPrestamo(){return tipoPrestamo;}
    public void setTipoPrestamo(String t){this.tipoPrestamo=t;}
    public String getNombre(){return nombre;}
    public void setNombre(String n){this.nombre=n;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public java.math.BigDecimal getSalarioBase(){return salarioBase;}
    public void setSalarioBase(java.math.BigDecimal s){this.salarioBase=s;}
}
