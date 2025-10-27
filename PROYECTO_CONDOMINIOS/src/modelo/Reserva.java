
package modelo;


public class Reserva {
    private String codigo;
    private String codResidente;
    private String codArea;
    private String fecha;
    private String horaInicio;
    private String horaFin;
    private String estado;

    public Reserva() {}

    public Reserva(String codigo, String codResidente, String codArea,
                   String fecha, String horaInicio, String horaFin, String estado) {
        this.codigo = codigo;
        this.codResidente = codResidente;
        this.codArea = codArea;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCodResidente() { return codResidente; }
    public void setCodResidente(String codResidente) { this.codResidente = codResidente; }

    public String getCodArea() { return codArea; }
    public void setCodArea(String codArea) { this.codArea = codArea; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHoraInicio() { return horaInicio; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }

    public String getHoraFin() { return horaFin; }
    public void setHoraFin(String horaFin) { this.horaFin = horaFin; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
