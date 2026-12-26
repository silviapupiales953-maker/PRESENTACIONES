/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;

public class Socio extends Persona {
    private String codigo;
    private List<Prestamo> prestamos = new ArrayList<>();

    public Socio(String nombre, String codigo) {
        super(nombre);
        this.codigo = codigo;
    }

    public Prestamo pedirPrestamo(Ejemplar ejemplar) {
        if (ejemplar == null || !ejemplar.estaLibre()) {
            return null;
        }
        Prestamo prestamo = new Prestamo(this, ejemplar);
        prestamos.add(prestamo);
        return prestamo;
    }

    public String getCodigo() {
        return codigo;
    }

    public List<Prestamo> getPrestamos() {
        return prestamos;
    }
}

