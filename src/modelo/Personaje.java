/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public abstract class Personaje {
    protected String nombre;
    protected String celularContacto;

    public Personaje(String nombre, String celularContacto) {
        this.nombre = nombre;
        this.celularContacto = celularContacto;
    }

    // Método listo: el hijo lo heredan funcionando
    public String saludar() {
        return "Hola, soy " + nombre + " (Contacto: " + celularContacto + ")";
    }

    // Método abstracto: Vacío, cada clase hija lo implementa a su manera
    public abstract String atacar();
}
