package co.com.crediya.solicitudes.infrastructure.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("usuarios")
public class UserEntity {
    @Id
    private Long id;
    private String nombres;
    private String apellidos;
    private String fechaNacimiento;
    private String direccion;
    private String telefono;
    private String email;
    private Double salarioBase;
    private String passwordHash;
    private String roles;
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getNombres(){return nombres;}
    public void setNombres(String n){this.nombres=n;}
    public String getApellidos(){return apellidos;}
    public void setApellidos(String a){this.apellidos=a;}
    public String getFechaNacimiento(){return fechaNacimiento;}
    public void setFechaNacimiento(String f){this.fechaNacimiento=f;}
    public String getDireccion(){return direccion;}
    public void setDireccion(String d){this.direccion=d;}
    public String getTelefono(){return telefono;}
    public void setTelefono(String t){this.telefono=t;}
    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public Double getSalarioBase(){return salarioBase;}
    public void setSalarioBase(Double s){this.salarioBase=s;}
    public String getPasswordHash(){return passwordHash;}
    public void setPasswordHash(String p){this.passwordHash=p;}
    public String getRoles(){return roles;}
    public void setRoles(String r){this.roles=r;}
}
