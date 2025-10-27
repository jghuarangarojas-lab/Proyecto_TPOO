
package modelo;


public class Asistencia {
    private String dni;
    private String nombre;
    private String cargo;
    private String fecha;
    private String hora;
    private String tipo; // Entrada o Salida

    public Asistencia() {}

    public Asistencia(String dni, String nombre, String cargo,
                      String fecha, String hora, String tipo) {
        this.dni = dni;
        this.nombre = nombre;
        this.cargo = cargo;
        this.fecha = fecha;
        this.hora = hora;
        this.tipo = tipo;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
