/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Bibliotecario extends Persona {
    private String turno;

    public Bibliotecario(String nombre, String turno) {
        super(nombre);
        this.turno = turno;
    }

    public String registrar(Prestamo prestamo) {
        return "Registrado por " + getNombre() + " (turno " + turno + "): "
                + prestamo.getSocio().getNombre() + " se lleva el ejemplar "
                + prestamo.getEjemplar().getNumero() + ". Devolver el "
                + prestamo.getFecha();
    }
}
