package co.com.crediya.solicitudes.infrastructure.dto;

public class UserRequestDto {
    private String nombres;
    private String apellidos;
    private String fechaNacimiento;
    private String direccion;
    private String telefono;
    private String email;
    private Double salarioBase;
    private String password;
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
    public String getPassword(){return password;}
    public void setPassword(String p){this.password=p;}
}
