
package modelo;


public class Personal {
    private String codigo;
    private String nombre;
    private String dni;
    private String cargo;
    private String telefono;
    private String horario;
    private String estado;

    public Personal() {}

    public Personal(String codigo, String nombre, String dni, String cargo,
                    String telefono, String horario, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.dni = dni;
        this.cargo = cargo;
        this.telefono = telefono;
        this.horario = horario;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
