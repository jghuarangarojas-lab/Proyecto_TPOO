
package modelo;


public class Residente {
    private String codigo;
    private String nombre;
    private String dni;
    private String telefono;
    private String email;
    private String torre;
    private String departamento;
    private String estado;

    public Residente() {}

    public Residente(String codigo, String nombre, String dni, String telefono,
                     String email, String torre, String departamento, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
        this.email = email;
        this.torre = torre;
        this.departamento = departamento;
        this.estado = estado;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTorre() { return torre; }
    public void setTorre(String torre) { this.torre = torre; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
