package modelo;

public class Docente extends Empleado {

    private int horasClase;
    private double valorHora;

    public Docente(String nombre, String cedula, int horasClase, double valorHora) {
        super(nombre, cedula);
        this.horasClase = horasClase;
        this.valorHora = valorHora;
    }

    public int getHorasClase() { return horasClase; }
    public void setHorasClase(int horasClase) { this.horasClase = horasClase; }

    public double getValorHora() { return valorHora; }
    public void setValorHora(double valorHora) { this.valorHora = valorHora; }

    @Override
    public double calcularSalario() {
        return horasClase * valorHora;
    }

    @Override
    public String getCargo() {
        return "Docente";
    }
}
