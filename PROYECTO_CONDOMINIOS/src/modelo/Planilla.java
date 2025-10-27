
package modelo;

public class Planilla {
    private String codigo;
    private String codPersonal;
    private String mes;
    private int anio;
    private double basico;
    private double descuento;
    private double bono;
    private double total;

    public Planilla() {}

    public Planilla(String codigo, String codPersonal, String mes, int anio,
                    double basico, double descuento, double bono, double total) {
        this.codigo = codigo;
        this.codPersonal = codPersonal;
        this.mes = mes;
        this.anio = anio;
        this.basico = basico;
        this.descuento = descuento;
        this.bono = bono;
        this.total = total;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getCodPersonal() { return codPersonal; }
    public void setCodPersonal(String codPersonal) { this.codPersonal = codPersonal; }

    public String getMes() { return mes; }
    public void setMes(String mes) { this.mes = mes; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public double getBasico() { return basico; }
    public void setBasico(double basico) { this.basico = basico; }

    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }

    public double getBono() { return bono; }
    public void setBono(double bono) { this.bono = bono; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
