
package modelo;

public class Visitante {
    private String dni;
    private String nombre;
    private String motivo;
    private String residenteVisitado;
    private String horaEntrada;
    private String horaSalida;

    public Visitante() {}

    public Visitante(String dni, String nombre, String motivo,
                     String residenteVisitado, String horaEntrada, String horaSalida) {
        this.dni = dni;
        this.nombre = nombre;
        this.motivo = motivo;
        this.residenteVisitado = residenteVisitado;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getResidenteVisitado() { return residenteVisitado; }
    public void setResidenteVisitado(String residenteVisitado) { this.residenteVisitado = residenteVisitado; }

    public String getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(String horaEntrada) { this.horaEntrada = horaEntrada; }

    public String getHoraSalida() { return horaSalida; }
    public void setHoraSalida(String horaSalida) { this.horaSalida = horaSalida; }
}
