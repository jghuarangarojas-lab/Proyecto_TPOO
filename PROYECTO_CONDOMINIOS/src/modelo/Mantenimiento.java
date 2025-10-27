
package modelo;


public class Mantenimiento {
    private String codigo;
    private String codResidente;
    private String descripcion;
    private String prioridad;
    private String responsable;
    private String estado;
    private String fecha;

    public Mantenimiento() {}

    public Mantenimiento(String codigo, String codResidente, String descripcion,
                         String prioridad, String responsable, String estado, String fecha) {
        this.codigo = codigo;
        this.codResidente = codResidente;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.responsable = responsable;
        this.estado = estado;
        this.fecha = fecha;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCodResidente() { return codResidente; }
    public void setCodResidente(String codResidente) { this.codResidente = codResidente; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public String getResponsable() { return responsable; }
    public void setResponsable(String responsable) { this.responsable = responsable; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
}
