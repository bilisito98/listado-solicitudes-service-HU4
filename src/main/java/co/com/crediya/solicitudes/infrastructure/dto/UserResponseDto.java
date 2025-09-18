package co.com.crediya.solicitudes.infrastructure.dto;

public class UserResponseDto {
    private Long id;
    private String nombres;
    private String apellidos;
    private String email;
    private Double salarioBase;
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getNombres(){return nombres;}
    public void setNombres(String n){this.nombres=n;}
    public String getApellidos(){return apellidos;}
    public void setApellidos(String a){this.apellidos=a;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public Double getSalarioBase(){return salarioBase;}
    public void setSalarioBase(Double s){this.salarioBase=s;}
}
