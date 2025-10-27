
package modelo;


public class Pago {
    private String codigo;
    private String codResidente;
    private double monto;
    private String fecha;
    private String estado;
    private String observacion;

    public Pago() {}

    public Pago(String codigo, String codResidente, double monto, String fecha, String estado, String observacion) {
        this.codigo = codigo;
        this.codResidente = codResidente;
        this.monto = monto;
        this.fecha = fecha;
        this.estado = estado;
        this.observacion = observacion;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCodResidente() { return codResidente; }
    public void setCodResidente(String codResidente) { this.codResidente = codResidente; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
}
