package vista;

import modelo.Conserje;
import modelo.Docente;
import modelo.Empleado;
import modelo.Rector;

public class Main {

    public static void main(String[] args) {
        Empleado docente = new Docente("Ana Pérez", "1001", 80, 12.5);
        Empleado rector = new Rector("Luis Torres", "1002", 1800, 400);
        Empleado conserje = new Conserje("Carlos Mora", "1003", 600, 10, 4);

        System.out.println(" NÓMINA DE PAGOS");
        System.out.println(docente.getCargo() + " | " + docente.getNombre() + " | $" + docente.calcularSalario());
        System.out.println(rector.getCargo() + " | " + rector.getNombre() + " | $" + rector.calcularSalario());
        System.out.println(conserje.getCargo() + " | " + conserje.getNombre() + " | $" + conserje.calcularSalario());

        double total = docente.calcularSalario() + rector.calcularSalario() + conserje.calcularSalario();
        System.out.println("TOTAL NÓMINA: $" + total);
        
    }
