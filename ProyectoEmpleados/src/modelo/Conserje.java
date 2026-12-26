package modelo;

public class Conserje extends Empleado {

    private double sueldoBase;
    private int horasExtra;
    private double valorHoraExtra;

    public Conserje(String nombre, String cedula, double sueldoBase,
                    int horasExtra, double valorHoraExtra) {
        super(nombre, cedula);
        this.sueldoBase = sueldoBase;
        this.horasExtra = horasExtra;
        this.valorHoraExtra = valorHoraExtra;
    }

    public double getSueldoBase() 
    { return sueldoBase; }
    
    public void setSueldoBase(double sueldoBase) 
    { this.sueldoBase = sueldoBase; }

    public int getHorasExtra() 
    { return horasExtra; }
    
    public void setHorasExtra(int horasExtra) 
    { this.horasExtra = horasExtra; }

    public double getValorHoraExtra() 
    { return valorHoraExtra; }
    
    public void setValorHoraExtra(double valorHoraExtra) 
    { this.valorHoraExtra = valorHoraExtra; }

    @Override
    public double calcularSalario() {
        return sueldoBase + (horasExtra * valorHoraExtra);
    }

    @Override
    public String getCargo() {
        return "Conserje";
    }
}
