
package modelo;

public class Incidente {
    private String codigo;
    private String tipo;
    private String fecha;
    private String codResidente;
    private String descripcion;
    private double multa;
    private String estado;

    public Incidente() {}

    public Incidente(String codigo, String tipo, String fecha, String codResidente,
                     String descripcion, double multa, String estado) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.fecha = fecha;
        this.codResidente = codResidente;
        this.descripcion = descripcion;
        this.multa = multa;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getCodResidente() { return codResidente; }
    public void setCodResidente(String codResidente) { this.codResidente = codResidente; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getMulta() { return multa; }
    public void setMulta(double multa) { this.multa = multa; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
