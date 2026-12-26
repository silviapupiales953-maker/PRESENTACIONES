package modelo;

public class Rector extends Empleado {

    private double sueldoBase;
    private double bonificacion;

    public Rector(String nombre, String cedula, double sueldoBase, double bonificacion) {
        super(nombre, cedula);
        this.sueldoBase = sueldoBase;
        this.bonificacion = bonificacion;
    }

    public double getSueldoBase() { return sueldoBase; }
    public void setSueldoBase(double sueldoBase) { this.sueldoBase = sueldoBase; }

    public double getBonificacion() { return bonificacion; }
    public void setBonificacion(double bonificacion) { this.bonificacion = bonificacion; }

    @Override
    public double calcularSalario() {
        return sueldoBase + bonificacion;
    }

    @Override
    public String getCargo() {
        return "Rector";
    }
}
