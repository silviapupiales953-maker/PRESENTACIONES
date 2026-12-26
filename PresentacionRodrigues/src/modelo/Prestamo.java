/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

public class Prestamo implements Renovable {
    private LocalDate fecha;
    private Socio socio;
    private Ejemplar ejemplar;

    public Prestamo(Socio socio, Ejemplar ejemplar) {
        this.socio = socio;
        this.ejemplar = ejemplar;
        this.fecha = LocalDate.now().plusDays(7);
        ejemplar.setLibre(false);
    }

    @Override
    public void renovar() {
        fecha = fecha.plusDays(7);
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Socio getSocio() {
        return socio;
    }

    public Ejemplar getEjemplar() {
        return ejemplar;
    }
}
